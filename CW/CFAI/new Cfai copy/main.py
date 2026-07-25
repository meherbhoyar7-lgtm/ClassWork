import heapq
import math
import random
import os
from collections import deque, Counter
from flask import Flask, jsonify, request, render_template

GEMINI_API_KEY = os.environ.get("GEMINI_API_KEY", "")
chat_model = None

def init_llm():
    global chat_model
    try:
        import google.generativeai as genai
        if GEMINI_API_KEY:
            genai.configure(api_key=GEMINI_API_KEY)
            chat_model = genai.GenerativeModel('gemini-1.5-flash')
        else:
            chat_model = None
    except ImportError:
        chat_model = None

init_llm()

app = Flask(__name__)
GRID_SIZE = 10

EMPTY = 0
OBSTACLE = 1

TARGETS = {
    "irrigate":  {"cell": 2, "pos": (1, 5), "label": "Irrigation Hub"},
    "seed":      {"cell": 3, "pos": (3, 8), "label": "Seeding Zone"},
    "pesticide": {"cell": 4, "pos": (7, 3), "label": "Pesticide Station"},
    "harvest":   {"cell": 5, "pos": (5, 2), "label": "Harvest Depot"},
    "fertilize": {"cell": 6, "pos": (0, 7), "label": "Fertilizer Mixer"},
    "till":      {"cell": 7, "pos": (8, 2), "label": "Tilling Site"},
    "weed":      {"cell": 8, "pos": (4, 6), "label": "Weed Control"},
    "monitor":   {"cell": 9, "pos": (9, 6), "label": "Drone Scan Node"},
}

TERRAIN = {
    "mud_light": 10,
    "mud_deep":  11,
    "water":     12,
    "slope":     13,
}

BASE_COST = {
    EMPTY: 1.0,
    OBSTACLE: None,
    2: 1.0, 3: 1.0, 4: 1.0, 5: 1.0, 6: 1.0, 7: 1.0, 8: 1.0, 9: 1.0,
    TERRAIN["mud_light"]: 2.0,
    TERRAIN["mud_deep"]:  5.0,
    TERRAIN["water"]:     3.5,
    TERRAIN["slope"]:     2.5,
}

MISSION_POLICY = {
    "irrigate":  {"water": 1.2, "mud_deep": 2.0, "slope": 1.6},
    "harvest":   {"water": 1.8, "mud_deep": 2.5, "slope": 1.7},
    "seed":      {"water": 1.2, "mud_deep": 1.7, "slope": 1.3},
    "pesticide": {"water": 1.1, "mud_deep": 1.3, "slope": 1.2},
    "fertilize": {"water": 1.1, "mud_deep": 1.4, "slope": 1.2},
    "till":      {"water": 1.4, "mud_deep": 2.0, "slope": 1.6},
    "weed":      {"water": 1.2, "mud_deep": 1.6, "slope": 1.2},
    "monitor":   {"water": 1.0, "mud_deep": 1.0, "slope": 1.0},
    "custom":    {"water": 1.0, "mud_deep": 1.0, "slope": 1.0},
}

# ─────────────────────────────────────────────────────────────
#  BAYESIAN NETWORK – Farm Risk Assessment & Decision Support
# ─────────────────────────────────────────────────────────────
#
# A discrete Bayesian Network modelling causal relationships
# between weather, soil condition, pest pressure, crop health,
# and recommended actions.  Each node stores a CPT (conditional
# probability table) keyed on its parent states.
#
#    Weather ──┐
#              ├──▶ Soil Condition ──┐
#   Season ────┘                     ├──▶ Crop Health ──▶ Recommended Action
#              ┌─── Pest Pressure ───┘
#   Humidity ──┘
# ─────────────────────────────────────────────────────────────

class BayesianNode:
    """A single node in the Bayesian Network."""
    def __init__(self, name, states, parents=None, cpt=None):
        self.name = name
        self.states = states          # e.g. ["good", "moderate", "poor"]
        self.parents = parents or []  # list of parent node names
        self.cpt = cpt or {}          # {(parent_state_tuple): {state: prob}}

    def sample(self, parent_values):
        """Sample from this node given parent values."""
        key = tuple(parent_values[p] for p in self.parents) if self.parents else ()
        dist = self.cpt.get(key, {})
        if not dist:
            return random.choice(self.states)
        r = random.random()
        cumulative = 0.0
        for state, prob in dist.items():
            cumulative += prob
            if r <= cumulative:
                return state
        return self.states[-1]

    def probability(self, state, parent_values):
        """P(node=state | parents)."""
        key = tuple(parent_values.get(p, "") for p in self.parents) if self.parents else ()
        dist = self.cpt.get(key, {})
        return dist.get(state, 1.0 / len(self.states))


class BayesianNetwork:
    """A simple discrete Bayesian Network for farm risk inference."""
    def __init__(self):
        self.nodes = {}
        self._build()

    def _build(self):
        # ── Root nodes (no parents) ──
        self.nodes["Weather"] = BayesianNode(
            "Weather",
            states=["sunny", "cloudy", "rainy", "stormy"],
            cpt={(): {"sunny": 0.35, "cloudy": 0.30, "rainy": 0.25, "stormy": 0.10}}
        )
        self.nodes["Season"] = BayesianNode(
            "Season",
            states=["spring", "summer", "monsoon", "winter"],
            cpt={(): {"spring": 0.25, "summer": 0.30, "monsoon": 0.25, "winter": 0.20}}
        )
        self.nodes["Humidity"] = BayesianNode(
            "Humidity",
            states=["low", "medium", "high"],
            cpt={(): {"low": 0.30, "medium": 0.45, "high": 0.25}}
        )

        # ── Soil Condition (depends on Weather + Season) ──
        soil_cpt = {}
        for w in ["sunny", "cloudy", "rainy", "stormy"]:
            for s in ["spring", "summer", "monsoon", "winter"]:
                if w in ("sunny", "cloudy") and s in ("spring", "summer"):
                    soil_cpt[(w, s)] = {"optimal": 0.60, "wet": 0.25, "waterlogged": 0.10, "dry": 0.05}
                elif w == "rainy" or s == "monsoon":
                    soil_cpt[(w, s)] = {"optimal": 0.20, "wet": 0.35, "waterlogged": 0.35, "dry": 0.10}
                elif w == "stormy":
                    soil_cpt[(w, s)] = {"optimal": 0.05, "wet": 0.20, "waterlogged": 0.60, "dry": 0.15}
                else:
                    soil_cpt[(w, s)] = {"optimal": 0.40, "wet": 0.30, "waterlogged": 0.15, "dry": 0.15}
        self.nodes["SoilCondition"] = BayesianNode(
            "SoilCondition",
            states=["optimal", "wet", "waterlogged", "dry"],
            parents=["Weather", "Season"],
            cpt=soil_cpt,
        )

        # ── Pest Pressure (depends on Humidity) ──
        pest_cpt = {
            ("low",):    {"none": 0.55, "low": 0.30, "moderate": 0.12, "high": 0.03},
            ("medium",): {"none": 0.25, "low": 0.35, "moderate": 0.30, "high": 0.10},
            ("high",):   {"none": 0.08, "low": 0.20, "moderate": 0.40, "high": 0.32},
        }
        self.nodes["PestPressure"] = BayesianNode(
            "PestPressure",
            states=["none", "low", "moderate", "high"],
            parents=["Humidity"],
            cpt=pest_cpt,
        )

        # ── Crop Health (depends on SoilCondition + PestPressure) ──
        crop_cpt = {}
        for soil in ["optimal", "wet", "waterlogged", "dry"]:
            for pest in ["none", "low", "moderate", "high"]:
                if soil == "optimal" and pest in ("none", "low"):
                    crop_cpt[(soil, pest)] = {"excellent": 0.60, "good": 0.28, "stressed": 0.10, "critical": 0.02}
                elif soil in ("wet", "optimal") and pest in ("moderate",):
                    crop_cpt[(soil, pest)] = {"excellent": 0.15, "good": 0.40, "stressed": 0.35, "critical": 0.10}
                elif soil == "waterlogged" or pest == "high":
                    crop_cpt[(soil, pest)] = {"excellent": 0.02, "good": 0.13, "stressed": 0.40, "critical": 0.45}
                elif soil == "dry":
                    crop_cpt[(soil, pest)] = {"excellent": 0.08, "good": 0.25, "stressed": 0.42, "critical": 0.25}
                else:
                    crop_cpt[(soil, pest)] = {"excellent": 0.20, "good": 0.35, "stressed": 0.30, "critical": 0.15}
        self.nodes["CropHealth"] = BayesianNode(
            "CropHealth",
            states=["excellent", "good", "stressed", "critical"],
            parents=["SoilCondition", "PestPressure"],
            cpt=crop_cpt,
        )

        # ── Recommended Action (depends on CropHealth) ──
        action_cpt = {
            ("excellent",): {"monitor_only": 0.65, "light_irrigation": 0.20, "fertilize": 0.10, "emergency_harvest": 0.05},
            ("good",):      {"monitor_only": 0.25, "light_irrigation": 0.35, "fertilize": 0.30, "emergency_harvest": 0.10},
            ("stressed",):  {"monitor_only": 0.05, "light_irrigation": 0.25, "fertilize": 0.40, "emergency_harvest": 0.30},
            ("critical",):  {"monitor_only": 0.02, "light_irrigation": 0.08, "fertilize": 0.25, "emergency_harvest": 0.65},
        }
        self.nodes["Action"] = BayesianNode(
            "Action",
            states=["monitor_only", "light_irrigation", "fertilize", "emergency_harvest"],
            parents=["CropHealth"],
            cpt=action_cpt,
        )

    def forward_sample(self, evidence=None):
        """
        Ancestral (forward) sampling.
        Optionally clamp evidence nodes.
        Returns dict of {node_name: sampled_state}.
        """
        evidence = evidence or {}
        order = ["Weather", "Season", "Humidity", "SoilCondition", "PestPressure", "CropHealth", "Action"]
        values = {}
        for name in order:
            if name in evidence:
                values[name] = evidence[name]
            else:
                values[name] = self.nodes[name].sample(values)
        return values

    def infer(self, query_node, evidence=None, n_samples=5000):
        """
        Approximate inference via rejection sampling.
        Returns P(query_node | evidence) as a dict {state: probability}.
        """
        evidence = evidence or {}
        counts = Counter()
        accepted = 0

        for _ in range(n_samples * 3):
            sample = self.forward_sample()
            # Check if sample is consistent with evidence
            consistent = all(sample.get(k) == v for k, v in evidence.items())
            if consistent:
                counts[sample[query_node]] += 1
                accepted += 1
                if accepted >= n_samples:
                    break

        if accepted == 0:
            return {s: 1.0 / len(self.nodes[query_node].states) for s in self.nodes[query_node].states}

        result = {}
        for state in self.nodes[query_node].states:
            result[state] = round(counts[state] / accepted, 4)
        return result

    def full_inference(self, evidence=None):
        """
        Run inference on all non-evidence nodes and return complete results.
        """
        evidence = evidence or {}
        query_nodes = ["Weather", "Season", "Humidity", "SoilCondition", "PestPressure", "CropHealth", "Action"]
        results = {}
        for node in query_nodes:
            if node not in evidence:
                results[node] = self.infer(node, evidence)
            else:
                results[node] = {evidence[node]: 1.0}
        return results

    def get_network_structure(self):
        """Return the network structure for visualization."""
        nodes_info = []
        edges = []
        for name, node in self.nodes.items():
            nodes_info.append({
                "id": name,
                "states": node.states,
                "parents": node.parents,
            })
            for parent in node.parents:
                edges.append({"from": parent, "to": name})
        return {"nodes": nodes_info, "edges": edges}

    def explain_inference(self, evidence=None):
        """Produce a human-readable explanation of the inference chain."""
        results = self.full_inference(evidence)
        evidence = evidence or {}

        # Find most probable state for each node
        summaries = {}
        for node_name, dist in results.items():
            best = max(dist, key=dist.get)
            summaries[node_name] = {"best": best, "prob": dist[best], "dist": dist}

        explanation_parts = []

        if "Weather" in evidence:
            explanation_parts.append(f"Given weather is **{evidence['Weather']}**")
        else:
            w = summaries["Weather"]
            explanation_parts.append(f"Weather is most likely **{w['best']}** ({w['prob']:.0%})")

        if "Season" in evidence:
            explanation_parts.append(f"in **{evidence['Season']}** season")
        else:
            s = summaries["Season"]
            explanation_parts.append(f"season likely **{s['best']}** ({s['prob']:.0%})")

        soil = summaries["SoilCondition"]
        explanation_parts.append(f"→ Soil is **{soil['best']}** ({soil['prob']:.0%})")

        pest = summaries["PestPressure"]
        explanation_parts.append(f"→ Pest pressure: **{pest['best']}** ({pest['prob']:.0%})")

        crop = summaries["CropHealth"]
        explanation_parts.append(f"→ Crop health: **{crop['best']}** ({crop['prob']:.0%})")

        action = summaries["Action"]
        explanation_parts.append(f"→ Recommended: **{action['best']}** ({action['prob']:.0%})")

        risk_score = 0.0
        crop_dist = summaries["CropHealth"]["dist"]
        risk_score += crop_dist.get("stressed", 0) * 0.5 + crop_dist.get("critical", 0) * 1.0
        pest_dist = summaries["PestPressure"]["dist"]
        risk_score += pest_dist.get("moderate", 0) * 0.3 + pest_dist.get("high", 0) * 0.7
        risk_score = min(1.0, risk_score)

        if risk_score < 0.25:
            risk_label = "LOW"
        elif risk_score < 0.55:
            risk_label = "MODERATE"
        elif risk_score < 0.80:
            risk_label = "HIGH"
        else:
            risk_label = "CRITICAL"

        return {
            "explanation": " | ".join(explanation_parts),
            "summaries": summaries,
            "risk_score": round(risk_score, 3),
            "risk_label": risk_label,
        }


# Instantiate the Bayesian Network
bayes_net = BayesianNetwork()

# ─────────────────────────────────────────────────────────────
#  PATHFINDING
# ─────────────────────────────────────────────────────────────

def in_bounds(r, c):
    return 0 <= r < GRID_SIZE and 0 <= c < GRID_SIZE

def is_fixed_target(v):
    return v in {2, 3, 4, 5, 6, 7, 8, 9}

def safe_pair(p):
    r = int(p[0]); c = int(p[1])
    r = max(0, min(GRID_SIZE - 1, r))
    c = max(0, min(GRID_SIZE - 1, c))
    return [r, c]

def generate_farm_map():
    grid = [[EMPTY for _ in range(GRID_SIZE)] for _ in range(GRID_SIZE)]

    obstacles = [(2, 2), (2, 3), (2, 4), (5, 7), (6, 7), (7, 7), (4, 1), (4, 2)]
    for r, c in obstacles:
        grid[r][c] = OBSTACLE

    starter_terrain = [
        (1, 1, TERRAIN["mud_light"]),
        (1, 2, TERRAIN["mud_light"]),
        (7, 2, TERRAIN["mud_deep"]),
        (0, 3, TERRAIN["water"]),
        (0, 4, TERRAIN["water"]),
        (6, 2, TERRAIN["slope"]),
        (6, 3, TERRAIN["slope"]),
    ]
    for r, c, t in starter_terrain:
        if grid[r][c] == EMPTY:
            grid[r][c] = t

    for _, v in TARGETS.items():
        r, c = v["pos"]
        grid[r][c] = v["cell"]

    return grid

farm_map = generate_farm_map()
robot_pos = [0, 0]

def cell_cost(cell_value, mission="custom"):
    base = BASE_COST.get(cell_value, 1.0)
    if base is None:
        return None
    policy = MISSION_POLICY.get(mission, MISSION_POLICY["custom"])
    if cell_value == TERRAIN["mud_deep"]:
        return base * policy["mud_deep"]
    if cell_value == TERRAIN["water"]:
        return base * policy["water"]
    if cell_value == TERRAIN["slope"]:
        return base * policy["slope"]
    return base

def get_neighbors(pos, grid, diagonal=False, mission="custom"):
    r, c = pos
    dirs = [(-1, 0), (1, 0), (0, -1), (0, 1)]
    if diagonal:
        dirs += [(-1, -1), (-1, 1), (1, -1), (1, 1)]

    for dr, dc in dirs:
        nr, nc = r + dr, c + dc
        if not in_bounds(nr, nc):
            continue
        cv = grid[nr][nc]
        cost = cell_cost(cv, mission=mission)
        if cost is None:
            continue
        step_mult = math.sqrt(2) if (diagonal and dr != 0 and dc != 0) else 1.0
        yield (nr, nc), cost * step_mult

def heuristic(a, b, diagonal=False):
    if not diagonal:
        return abs(a[0] - b[0]) + abs(a[1] - b[1])
    return max(abs(a[0] - b[0]), abs(a[1] - b[1]))

def reconstruct(came, goal):
    if goal not in came:
        return []
    path = []
    cur = goal
    while cur is not None:
        path.append(cur)
        cur = came[cur]
    path.reverse()
    return path

def line_of_sight(grid, a, b):
    # Bresenham-like check for obstacle-only; terrain costs aren't considered here.
    (x0, y0) = a
    (x1, y1) = b
    dx = abs(x1 - x0)
    dy = abs(y1 - y0)
    sx = 1 if x0 < x1 else -1
    sy = 1 if y0 < y1 else -1
    err = dx - dy

    x, y = x0, y0
    while True:
        if grid[x][y] == OBSTACLE:
            return False
        if (x, y) == (x1, y1):
            return True
        e2 = 2 * err
        if e2 > -dy:
            err -= dy
            x += sx
        if e2 < dx:
            err += dx
            y += sy

def dist(a, b):
    return math.sqrt((a[0] - b[0]) ** 2 + (a[1] - b[1]) ** 2)

def solve_theta_star(start, goal, grid, diagonal=True, mission="custom"):
    explored = []
    start = tuple(start)
    goal = tuple(goal)

    pq = [(0.0, start)]
    parent = {start: None}
    g = {start: 0.0}
    closed = set()

    while pq:
        _, cur = heapq.heappop(pq)
        if cur in closed:
            continue
        closed.add(cur)
        explored.append(cur)

        if cur == goal:
            break

        for nxt, step_cost in get_neighbors(cur, grid, diagonal=True, mission=mission):
            if parent[cur] is not None and line_of_sight(grid, parent[cur], nxt):
                p = parent[cur]
                new_g = g[p] + dist(p, nxt) * (cell_cost(grid[nxt[0]][nxt[1]], mission=mission) or 1.0)
                new_parent = p
            else:
                new_g = g[cur] + step_cost
                new_parent = cur

            if nxt not in g or new_g < g[nxt]:
                g[nxt] = new_g
                parent[nxt] = new_parent
                f = new_g + heuristic(nxt, goal, diagonal=True)
                heapq.heappush(pq, (f, nxt))

    return reconstruct(parent, goal), explored

def solve_bidirectional_dijkstra(start, goal, grid, diagonal=False, mission="custom"):
    start = tuple(start); goal = tuple(goal)
    explored = []
    if start == goal:
        return [start], [start]

    f_pq = [(0.0, start)]
    b_pq = [(0.0, goal)]
    f_g = {start: 0.0}
    b_g = {goal: 0.0}
    f_prev = {start: None}
    b_prev = {goal: None}
    f_closed = set()
    b_closed = set()

    meet = None
    best = float("inf")

    while f_pq and b_pq:
        fg, cur = heapq.heappop(f_pq)
        if cur not in f_closed:
            f_closed.add(cur)
            explored.append(cur)

            if cur in b_closed:
                total = f_g[cur] + b_g[cur]
                if total < best:
                    best = total
                    meet = cur

            for nxt, cost in get_neighbors(cur, grid, diagonal=diagonal, mission=mission):
                ng = f_g[cur] + cost
                if nxt not in f_g or ng < f_g[nxt]:
                    f_g[nxt] = ng
                    f_prev[nxt] = cur
                    heapq.heappush(f_pq, (ng, nxt))

        bg, cur2 = heapq.heappop(b_pq)
        if cur2 not in b_closed:
            b_closed.add(cur2)
            explored.append(cur2)

            if cur2 in f_closed:
                total = f_g[cur2] + b_g[cur2]
                if total < best:
                    best = total
                    meet = cur2

            for nxt, cost in get_neighbors(cur2, grid, diagonal=diagonal, mission=mission):
                ng = b_g[cur2] + cost
                if nxt not in b_g or ng < b_g[nxt]:
                    b_g[nxt] = ng
                    b_prev[nxt] = cur2
                    heapq.heappush(b_pq, (ng, nxt))

        if meet is not None:
            break

    if meet is None:
        return [], explored

    left = []
    cur = meet
    while cur is not None:
        left.append(cur)
        cur = f_prev.get(cur)
    left.reverse()

    right = []
    cur = b_prev.get(meet)
    while cur is not None:
        right.append(cur)
        cur = b_prev.get(cur)

    return left + right, explored

def solve_beam_search(start, goal, grid, diagonal=False, mission="custom", beam_width=6):
    start = tuple(start); goal = tuple(goal)
    explored = []

    frontier = [(heuristic(start, goal, diagonal=diagonal), start)]
    came = {start: None}
    g = {start: 0.0}

    while frontier:
        frontier.sort(key=lambda x: x[0])
        frontier = frontier[:beam_width]

        new_frontier = []
        for _, cur in frontier:
            explored.append(cur)
            if cur == goal:
                return reconstruct(came, goal), explored

            for nxt, step_cost in get_neighbors(cur, grid, diagonal=diagonal, mission=mission):
                ng = g[cur] + step_cost
                if nxt not in g or ng < g[nxt]:
                    g[nxt] = ng
                    came[nxt] = cur
                    score = ng + heuristic(nxt, goal, diagonal=diagonal)
                    new_frontier.append((score, nxt))

        frontier = new_frontier

    return [], explored

def solve_pathfinding(algo, start, goal, grid, diagonal=False, mission="custom"):
    explored = []
    start = safe_pair(start); goal = safe_pair(goal)

    if algo == "Theta*":
        return solve_theta_star(start, goal, grid, diagonal=True, mission=mission)

    if algo == "Beam Search":
        return solve_beam_search(start, goal, grid, diagonal=diagonal, mission=mission)

    if algo in ["BFS", "DFS"]:
        q = deque([tuple(start)])
        came = {tuple(start): None}
        while q:
            cur = q.pop() if algo == "DFS" else q.popleft()
            explored.append(cur)
            if cur == tuple(goal):
                break
            for nxt, _ in get_neighbors(cur, grid, diagonal=diagonal, mission=mission):
                if nxt not in came:
                    came[nxt] = cur
                    q.append(nxt)
        return reconstruct(came, tuple(goal)), explored

    if algo == "Bidirectional BFS":
        if tuple(start) == tuple(goal):
            return [tuple(start)], [tuple(start)]
        f_q, b_q = deque([tuple(start)]), deque([tuple(goal)])
        f_prev, b_prev = {tuple(start): None}, {tuple(goal): None}
        meet = None

        while f_q and b_q and meet is None:
            cf = f_q.popleft()
            explored.append(cf)
            for nxt, _ in get_neighbors(cf, grid, diagonal=diagonal, mission=mission):
                if nxt not in f_prev:
                    f_prev[nxt] = cf
                    f_q.append(nxt)
                if nxt in b_prev:
                    meet = nxt
                    break

            if meet is not None:
                break

            cb = b_q.popleft()
            explored.append(cb)
            for nxt, _ in get_neighbors(cb, grid, diagonal=diagonal, mission=mission):
                if nxt not in b_prev:
                    b_prev[nxt] = cb
                    b_q.append(nxt)
                if nxt in f_prev:
                    meet = nxt
                    break

        if meet is None:
            return [], explored

        left = []
        cur = meet
        while cur is not None:
            left.append(cur)
            cur = f_prev[cur]
        left.reverse()

        right = []
        cur = b_prev[meet]
        while cur is not None:
            right.append(cur)
            cur = b_prev[cur]

        return left + right, explored

    if algo == "Bidirectional Dijkstra":
        return solve_bidirectional_dijkstra(start, goal, grid, diagonal=diagonal, mission=mission)

    # Weighted (A*, Dijkstra, UCS, Greedy)
    pq = [(0.0, tuple(start))]
    came = {tuple(start): None}
    g = {tuple(start): 0.0}
    closed = set()

    while pq:
        _, cur = heapq.heappop(pq)
        if cur in closed:
            continue
        closed.add(cur)
        explored.append(cur)

        if cur == tuple(goal):
            break

        for nxt, step_cost in get_neighbors(cur, grid, diagonal=diagonal, mission=mission):
            ng = g[cur] + step_cost
            if nxt not in g or ng < g[nxt]:
                g[nxt] = ng
                came[nxt] = cur

                if algo == "A*":
                    pr = ng + heuristic(nxt, tuple(goal), diagonal=diagonal)
                elif algo == "Greedy":
                    pr = heuristic(nxt, tuple(goal), diagonal=diagonal)
                else:
                    pr = ng
                heapq.heappush(pq, (pr, nxt))

    return reconstruct(came, tuple(goal)), explored

def stats(grid):
    flat = [v for row in grid for v in row]
    c = Counter(flat)
    return {
        "obstacles":  int(c.get(OBSTACLE, 0)),
        "mud_light":  int(c.get(TERRAIN["mud_light"], 0)),
        "mud_deep":   int(c.get(TERRAIN["mud_deep"], 0)),
        "water":      int(c.get(TERRAIN["water"], 0)),
        "slope":      int(c.get(TERRAIN["slope"], 0)),
    }

def telemetry(path, explored, mission="custom"):
    if not path:
        return {"fuelBurned": 0.0, "batteryDrain": 0.0, "nodesVisited": len(explored),
                "etaSec": 0.0, "routeCost": 0.0, "payloadDrainPct": 0.0}

    payload_rate = {
        "irrigate": 0.35, "harvest": 0.45, "fertilize": 0.25, "pesticide": 0.20,
        "seed": 0.18, "till": 0.30, "weed": 0.22, "monitor": 0.08, "custom": 0.20
    }.get(mission, 0.20)

    route_cost = 0.0
    for i in range(1, len(path)):
        r, c = path[i]
        route_cost += (cell_cost(farm_map[r][c], mission=mission) or 0.0)

    steps = max(0, len(path) - 1)
    explored_count = len(explored)

    fuel = round(0.9 * steps + 0.55 * route_cost, 1)
    battery = round(0.6 * steps + 0.08 * explored_count + 0.15 * route_cost, 1)
    eta = round(steps * 0.8 + route_cost * 0.25, 1)

    return {
        "fuelBurned": fuel,
        "batteryDrain": battery,
        "nodesVisited": explored_count,
        "etaSec": eta,
        "routeCost": round(route_cost, 2),
        "payloadDrainPct": round(steps * payload_rate, 1),
    }


# ─────────────────────────────────────────────────────────────
#  FLASK ROUTES
# ─────────────────────────────────────────────────────────────

@app.route("/")
def index():
    return render_template("index.html")

@app.route("/api/state", methods=["GET"])
def api_state():
    season = random.choice(["Early Summer", "Monsoon Edge", "Dry Spell", "Cool Evening", "Peak Growth"])
    return jsonify({
        "grid": farm_map,
        "robot": robot_pos,
        "gridSize": GRID_SIZE,
        "targets": {k: {"pos": v["pos"], "cell": v["cell"], "label": v["label"]} for k, v in TARGETS.items()},
        "terrain": TERRAIN,
        "stats": stats(farm_map),
        "season": season,
        "algorithms": [
            "A*", "Dijkstra", "UCS", "Greedy",
            "BFS", "DFS",
            "Bidirectional BFS", "Bidirectional Dijkstra",
            "Theta*", "Beam Search"
        ]
    })

@app.route("/api/update_cell", methods=["POST"])
def api_update_cell():
    data = request.json or {}
    r = int(data.get("row", -1))
    c = int(data.get("col", -1))
    val = int(data.get("value", OBSTACLE))

    if not in_bounds(r, c):
        return jsonify({"status": "error", "message": "out of bounds"}), 400

    existing = farm_map[r][c]
    if is_fixed_target(existing) and val != EMPTY:
        return jsonify({"status": "error", "message": "That cell is a fixed target. Use Clear first."}), 400

    farm_map[r][c] = val
    return jsonify({"status": "updated", "grid": farm_map, "stats": stats(farm_map)})

@app.route("/api/plan", methods=["POST"])
def api_plan():
    data = request.json or {}
    algo = data.get("algorithm", "A*")
    start = safe_pair(data.get("start", [0, 0]))
    goal = safe_pair(data.get("goal", [7, 3]))
    diagonal = bool(data.get("diagonal", False))
    mission = data.get("mission", "custom")

    global robot_pos
    robot_pos = start[:]

    path, explored = solve_pathfinding(algo, start, goal, farm_map, diagonal=diagonal, mission=mission)
    if path:
        robot_pos = [path[-1][0], path[-1][1]]

    return jsonify({
        "path": path,
        "explored": explored,
        "robot_new_pos": robot_pos,
        "telemetry": telemetry(path, explored, mission=mission),
        "stats": stats(farm_map)
    })

@app.route("/api/mission_plan", methods=["POST"])
def api_mission_plan():
    data = request.json or {}
    algo = data.get("algorithm", "A*")
    start = safe_pair(data.get("start", [0, 0]))
    diagonal = bool(data.get("diagonal", False))
    mission = data.get("mission", "custom")
    waypoints_raw = data.get("waypoints", [])

    waypoints = []
    for wp in waypoints_raw:
        try:
            wp2 = safe_pair(wp)
            waypoints.append((wp2[0], wp2[1]))
        except Exception:
            pass

    if not waypoints:
        return jsonify({"status": "error", "message": "No waypoints provided"}), 400

    remaining = set(waypoints)
    ordered = []
    cur = (start[0], start[1])
    while remaining:
        nxt = min(remaining, key=lambda p: heuristic(cur, p, diagonal=diagonal))
        ordered.append(nxt)
        remaining.remove(nxt)
        cur = nxt

    full_path = []
    full_explored = []
    current = start

    for wp in ordered:
        leg_path, leg_explored = solve_pathfinding(algo, current, wp, farm_map, diagonal=diagonal, mission=mission)
        full_explored.extend(leg_explored)

        if not leg_path:
            return jsonify({
                "status": "blocked",
                "orderedWaypoints": ordered,
                "path": full_path,
                "explored": full_explored,
                "telemetry": telemetry(full_path, full_explored, mission=mission),
                "stats": stats(farm_map),
                "message": f"Waypoint {wp} unreachable"
            })

        if full_path and leg_path and leg_path[0] == full_path[-1]:
            leg_path = leg_path[1:]

        full_path.extend(leg_path)
        current = [wp[0], wp[1]]

    global robot_pos
    robot_pos = [full_path[-1][0], full_path[-1][1]] if full_path else start[:]

    return jsonify({
        "status": "ok",
        "orderedWaypoints": ordered,
        "path": full_path,
        "explored": full_explored,
        "robot_new_pos": robot_pos,
        "telemetry": telemetry(full_path, full_explored, mission=mission),
        "stats": stats(farm_map)
    })


# ─────────────────────────────────────────────────────────────
#  BAYESIAN NETWORK API
# ─────────────────────────────────────────────────────────────

@app.route("/api/bayesian/structure", methods=["GET"])
def api_bayes_structure():
    """Return the Bayesian Network structure for frontend visualization."""
    return jsonify(bayes_net.get_network_structure())

@app.route("/api/bayesian/infer", methods=["POST"])
def api_bayes_infer():
    """
    Run Bayesian inference.
    Body: {"evidence": {"Weather": "rainy", "Humidity": "high"}, "query": "CropHealth"}
    """
    data = request.json or {}
    evidence = data.get("evidence", {})
    query = data.get("query", None)

    # Validate evidence keys
    valid_nodes = set(bayes_net.nodes.keys())
    evidence = {k: v for k, v in evidence.items() if k in valid_nodes}

    if query and query in valid_nodes:
        result = bayes_net.infer(query, evidence)
        explanation = bayes_net.explain_inference(evidence)
        return jsonify({
            "query": query,
            "evidence": evidence,
            "distribution": result,
            "explanation": explanation["explanation"],
            "risk_score": explanation["risk_score"],
            "risk_label": explanation["risk_label"],
        })
    else:
        # Full inference on all nodes
        explanation = bayes_net.explain_inference(evidence)
        full_results = bayes_net.full_inference(evidence)
        return jsonify({
            "evidence": evidence,
            "results": full_results,
            "explanation": explanation["explanation"],
            "risk_score": explanation["risk_score"],
            "risk_label": explanation["risk_label"],
            "summaries": {k: {"best": v["best"], "prob": v["prob"]}
                          for k, v in explanation["summaries"].items()},
        })

@app.route("/api/bayesian/sample", methods=["POST"])
def api_bayes_sample():
    """Generate a single forward sample from the network."""
    data = request.json or {}
    evidence = data.get("evidence", {})
    valid_nodes = set(bayes_net.nodes.keys())
    evidence = {k: v for k, v in evidence.items() if k in valid_nodes}
    sample = bayes_net.forward_sample(evidence)
    return jsonify({"sample": sample})


# ─────────────────────────────────────────────────────────────
#  CHAT
# ─────────────────────────────────────────────────────────────

@app.route("/api/chat", methods=["POST"])
def api_chat():
    global GEMINI_API_KEY
    data = request.json or {}
    msg = (data.get("message") or "").strip()
    
    if msg.startswith("/key "):
        GEMINI_API_KEY = msg.split(" ", 1)[1].strip()
        init_llm()
        return jsonify({"reply": "API key successfully updated! The LLM advisor is now active."})

    mission = (data.get("activeTask") or "custom").strip() or "custom"
    algo = (data.get("algo") or "A*").strip() or "A*"
    diagonal = bool(data.get("diagonal", False))
    pathLen = data.get("pathLen", 0)
    exploredLen = data.get("exploredLen", 0)

    s = stats(farm_map)
    risk_data = bayes_net.explain_inference()

    context = (
        f"Farm Grid System Stats: {s['obstacles']} obstacles, {s['mud_light']} light mud, "
        f"{s['mud_deep']} deep mud, {s['water']} water, {s['slope']} slope.\n"
        f"Current Algorithm: {algo} (Diagonal: {diagonal})\n"
        f"Current Mission: {mission}\n"
        f"Last Path Length: {pathLen} nodes, Explored: {exploredLen} nodes.\n"
        f"Risk Assessment: {risk_data['risk_label']} (Score: {risk_data['risk_score']})\n"
        f"Bayesian Analysis: {risk_data['explanation']}"
    )

    if chat_model:
        prompt = (
            "You are AgroBot OS, an advanced, highly professional, and technical AI assistant "
            "for an agricultural pathfinding and risk assessment dashboard. You provide precise, "
            "classy, and insightful answers.\n\n"
            f"--- SYSTEM TELEMETRY ---\n{context}\n----------------------\n\n"
            f"User Query: {msg}\n\n"
            "Respond concisely using markdown. Do not hallucinate capabilities you don't have. "
            "Refer to the system telemetry to give highly relevant answers. Keep it under 3 paragraphs."
        )
        try:
            response = chat_model.generate_content(prompt)
            reply = response.text
        except Exception as e:
            reply = f"**LLM Subsystem Error:** {str(e)}\n\nPlease verify your API key or connectivity."
    else:
        msg_l = msg.lower()
        if "algorithm" in msg_l or "which" in msg_l or "path" in msg_l:
            reply = f"Based on current telemetry ({s['mud_deep']} deep mud cells, {s['water']} water cells):\n- Use **A*** or **Dijkstra** for exact cost routing around terrain penalties.\n- Use **Theta*** if diagonal movement is active for optimized line-of-sight traversal."
        elif "risk" in msg_l or "bayesian" in msg_l:
            reply = f"**Bayesian Inference Engine**\nRisk Level: **{risk_data['risk_label']}**\nAnalysis: {risk_data['explanation']}\n\n*Modify evidence nodes in the Bayesian tab to recalculate probabilistic outcomes.*"
        elif "stats" in msg_l or "grid" in msg_l:
            reply = f"**Tactical Grid Overview**\n- Obstacles: {s['obstacles']}\n- Waterlogged: {s['water']}\n- Deep Mud: {s['mud_deep']}\n- Slopes: {s['slope']}\n\nAlgorithm [{algo}] is loaded."
        else:
            reply = "LLM Engine offline. Operating in structural query mode.\n\nTo enable conversational intelligence, type `/key YOUR_GEMINI_API_KEY` or export `GEMINI_API_KEY`."

    return jsonify({"reply": reply})

@app.route("/api/reset", methods=["POST"])
def api_reset():
    global farm_map, robot_pos
    farm_map = generate_farm_map()
    robot_pos = [0, 0]
    return jsonify({"status": "reset", "grid": farm_map, "robot": robot_pos, "stats": stats(farm_map)})

if __name__ == "__main__":
    app.run(debug=True, port=5002)