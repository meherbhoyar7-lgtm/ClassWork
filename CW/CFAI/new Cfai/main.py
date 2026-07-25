import os
import sys
import heapq
import math
import random
from collections import deque, Counter
from flask import Flask, jsonify, request, render_template

app = Flask(__name__, template_folder="templates", static_folder="static")

# Grid Configuration
GRID_SIZE = 12

# Cell State Enums
EMPTY = 0
OBSTACLE = 1

TARGETS = {
    "irrigate": {"cell": 2, "pos": (1, 5), "label": "Irrigation Hub", "emoji": "💧"},
    "seed": {"cell": 3, "pos": (3, 10), "label": "Seeding Zone", "emoji": "🌱"},
    "pesticide": {"cell": 4, "pos": (9, 3), "label": "Pesticide Station", "emoji": "🧪"},
    "harvest": {"cell": 5, "pos": (5, 2), "label": "Harvest Depot", "emoji": "🌾"},
    "fertilize": {"cell": 6, "pos": (0, 8), "label": "Fertilizer Mixer", "emoji": "⚗️"},
    "till": {"cell": 7, "pos": (10, 2), "label": "Tilling Site", "emoji": "⛏️"},
    "weed": {"cell": 8, "pos": (4, 7), "label": "Weed Control", "emoji": "🌿"},
    "monitor": {"cell": 9, "pos": (11, 8), "label": "Drone Scan Node", "emoji": "🛸"},
}

TERRAIN = {
    "mud_light": 10,
    "mud_deep": 11,
    "water": 12,
    "slope": 13,
}

BASE_COST = {
    EMPTY: 1.0,
    OBSTACLE: None,
    2: 1.0, 3: 1.0, 4: 1.0, 5: 1.0, 6: 1.0, 7: 1.0, 8: 1.0, 9: 1.0,
    TERRAIN["mud_light"]: 2.0,
    TERRAIN["mud_deep"]: 5.0,
    TERRAIN["water"]: 3.5,
    TERRAIN["slope"]: 2.5,
}

MISSION_POLICY = {
    "irrigate": {"water": 1.1, "mud_deep": 1.9, "slope": 1.5},
    "harvest": {"water": 2.0, "mud_deep": 2.6, "slope": 1.8},
    "seed": {"water": 1.2, "mud_deep": 1.6, "slope": 1.3},
    "pesticide": {"water": 1.0, "mud_deep": 1.2, "slope": 1.1},
    "fertilize": {"water": 1.1, "mud_deep": 1.3, "slope": 1.2},
    "till": {"water": 1.5, "mud_deep": 2.2, "slope": 1.7},
    "weed": {"water": 1.2, "mud_deep": 1.5, "slope": 1.2},
    "monitor": {"water": 1.0, "mud_deep": 1.0, "slope": 1.0},
    "custom": {"water": 1.0, "mud_deep": 1.0, "slope": 1.0},
}

# Algorithm Info
ALGORITHMS_INFO = {
    "A* Threading": {
        "name": "A* Graph Explorer",
        "description": "Optimal pathfinding using heuristic-guided search. Best for balanced cost and speed.",
        "complexity": "O(log n)",
        "best_for": "Optimal routes with reasonable computation time",
        "speed": "Fast",
        "optimal": True
    },
    "Minimax (Lookahead)": {
        "name": "Minimax with Lookahead",
        "description": "Game-theoretic approach accounting for environmental variance and uncertainty.",
        "complexity": "O(b^d)",
        "best_for": "Adversarial environments with unpredictable terrain",
        "speed": "Moderate",
        "optimal": False
    },
    "Alpha-Beta Pruning": {
        "name": "Alpha-Beta Pruning",
        "description": "Optimized minimax with pruning for faster evaluation of game trees.",
        "complexity": "O(b^(d/2))",
        "best_for": "Complex decision trees with many branch options",
        "speed": "Moderate",
        "optimal": False
    },
    "Backtracking + FC": {
        "name": "CSP Backtracking",
        "description": "Constraint Satisfaction Problem solver with forward checking.",
        "complexity": "O(n^m)",
        "best_for": "Problems with strict constraints and limited search space",
        "speed": "Variable",
        "optimal": True
    },
    "Greedy Local Search": {
        "name": "Greedy Best-First",
        "description": "Always picks the locally best option based on heuristic evaluation.",
        "complexity": "O(n log n)",
        "best_for": "Quick approximations in large search spaces",
        "speed": "Very Fast",
        "optimal": False
    },
    "BFS": {
        "name": "Breadth-First Search",
        "description": "Explores all nodes at current depth before moving deeper.",
        "complexity": "O(V + E)",
        "best_for": "Unweighted graphs, shortest path in terms of hops",
        "speed": "Fast",
        "optimal": True
    },
    "DFS": {
        "name": "Depth-First Search",
        "description": "Explores as far as possible along each branch before backtracking.",
        "complexity": "O(V + E)",
        "best_for": "Memory-constrained environments, topology exploration",
        "speed": "Fast",
        "optimal": False
    },
}

WEATHER_STATES = ["dry", "humid", "rainy"]
SOIL_STATES = ["dry", "moist", "saturated"]
TERRAIN_RISK_STATES = ["low", "medium", "high"]
EQUIPMENT_STRESS_STATES = ["low", "moderate", "high"]
ROUTE_SAFETY_STATES = ["safe", "caution", "danger"]

P_WEATHER = {"dry": 0.35, "humid": 0.40, "rainy": 0.25}
P_SOIL_GIVEN_WEATHER = {
    "dry":   {"dry": 0.75, "moist": 0.20, "saturated": 0.05},
    "humid": {"dry": 0.20, "moist": 0.60, "saturated": 0.20},
    "rainy": {"dry": 0.02, "moist": 0.28, "saturated": 0.70},
}

def p_terrain_risk(soil_state, heaviness_idx):
    base = {
        "dry": {"low": 0.80, "medium": 0.15, "high": 0.05},
        "moist": {"low": 0.50, "medium": 0.40, "high": 0.10},
        "saturated": {"low": 0.10, "medium": 0.35, "high": 0.55},
    }[soil_state]
    if heaviness_idx == 1:
        base = {k: v * (1 + 0.25 * idx) for idx, (k, v) in enumerate(base.items())}
    elif heaviness_idx == 2:
        base = {k: v * (1 + 0.65 * idx) for idx, (k, v) in enumerate(base.items())}
    tot = sum(base.values())
    return {k: v / tot for k, v in base.items()}

def p_equipment_stress(terrain_risk, len_cat):
    base = {
        "low":    {"low": 0.80, "moderate": 0.15, "high": 0.05},
        "medium": {"low": 0.30, "moderate": 0.50, "high": 0.20},
        "high":   {"low": 0.05, "moderate": 0.30, "high": 0.65},
    }[terrain_risk]
    if len_cat == 1:
        base = {k: v * (1 + 0.2 * i) for i, (k, v) in enumerate(base.items())}
    elif len_cat == 2:
        base = {k: v * (1 + 0.5 * i) for i, (k, v) in enumerate(base.items())}
    tot = sum(base.values())
    return {k: v / tot for k, v in base.items()}

P_ROUTE_SAFETY = {
    ("low", "low"): {"safe": 0.95, "caution": 0.04, "danger": 0.01},
    ("low", "medium"): {"safe": 0.75, "caution": 0.20, "danger": 0.05},
    ("low", "high"): {"safe": 0.40, "caution": 0.45, "danger": 0.15},
    ("moderate", "low"): {"safe": 0.70, "caution": 0.25, "danger": 0.05},
    ("moderate", "medium"): {"safe": 0.50, "caution": 0.40, "danger": 0.10},
    ("moderate", "high"): {"safe": 0.15, "caution": 0.45, "danger": 0.40},
    ("high", "low"): {"safe": 0.30, "caution": 0.50, "danger": 0.20},
    ("high", "medium"): {"safe": 0.10, "caution": 0.40, "danger": 0.50},
    ("high", "high"): {"safe": 0.02, "caution": 0.18, "danger": 0.80},
}

def run_bayesian_inference(path, grid, mission="custom", weather_override=None):
    weather = weather_override or random.choices(list(P_WEATHER.keys()), weights=list(P_WEATHER.values()))[0]
    counts = {"mud_light": 0, "mud_deep": 0, "water": 0, "slope": 0}
    for r, c in path:
        v = grid[r][c]
        if v == TERRAIN["mud_light"]: counts["mud_light"] += 1
        if v == TERRAIN["mud_deep"]:  counts["mud_deep"] += 1
        if v == TERRAIN["water"]:     counts["water"] += 1
        if v == TERRAIN["slope"]:     counts["slope"] += 1

    heavy_factor = counts["mud_deep"] * 2.5 + counts["water"] * 1.8 + counts["slope"] * 1.2
    heaviness = 0 if heavy_factor == 0 else (1 if heavy_factor <= 4 else 2)
    len_cat = 0 if len(path) < 6 else (1 if len(path) <= 18 else 2)

    p_soil = P_SOIL_GIVEN_WEATHER[weather]
    map_soil = max(p_soil, key=p_soil.get)
    p_tr = p_terrain_risk(map_soil, heaviness)
    map_tr = max(p_tr, key=p_tr.get)
    p_es = p_equipment_stress(map_tr, len_cat)
    map_es = max(p_es, key=p_es.get)

    p_sf = {}
    for rs in ROUTE_SAFETY_STATES:
        p_sf[rs] = sum(p_es[es] * p_tr[tr] * P_ROUTE_SAFETY[(es, tr)][rs] for es in EQUIPMENT_STRESS_STATES for tr in TERRAIN_RISK_STATES)
    tot = sum(p_sf.values())
    p_sf = {k: v / tot for k, v in p_sf.items()}
    map_sf = max(p_sf, key=p_sf.get)

    score = round(p_sf.get("caution", 0) * 35 + p_sf.get("danger", 0) * 100, 1)
    advice = f"Weather: {weather.upper()}. Terrain risk: {map_tr.upper()}. Equipment stress: {map_es.upper()}."
    if map_sf == "danger":
        advice += f" ⚠️ CRITICAL: Consider rerouting for '{mission.upper()}' mission."

    return {
        "weather": weather,
        "soil_wetness": {"distribution": {k: round(v, 3) for k, v in p_soil.items()}, "map": map_soil},
        "terrain_risk": {"distribution": {k: round(v, 3) for k, v in p_tr.items()}, "map": map_tr},
        "equipment_stress": {"distribution": {k: round(v, 3) for k, v in p_es.items()}, "map": map_es},
        "route_safety": {"distribution": {k: round(v, 3) for k, v in p_sf.items()}, "map": map_sf},
        "risk_score": score,
        "advice": advice
    }

def in_bounds(r, c):
    return 0 <= r < GRID_SIZE and 0 <= c < GRID_SIZE

def cell_cost(cell_value, mission="custom"):
    base = BASE_COST.get(cell_value, 1.0)
    if base is None: return None
    policy = MISSION_POLICY.get(mission, MISSION_POLICY["custom"])
    if cell_value == TERRAIN["mud_light"]: return base
    if cell_value == TERRAIN["mud_deep"]:  return base * policy["mud_deep"]
    if cell_value == TERRAIN["water"]:     return base * policy["water"]
    if cell_value == TERRAIN["slope"]:     return base * policy["slope"]
    return base

def get_neighbors(pos, grid, diagonal=False, mission="custom"):
    r, c = pos
    steps = [(-1, 0), (1, 0), (0, -1), (0, 1)]
    if diagonal:
        steps += [(-1, -1), (-1, 1), (1, -1), (1, 1)]
    for dr, dc in steps:
        nr, nc = r + dr, c + dc
        if in_bounds(nr, nc):
            cv = grid[nr][nc]
            cost = cell_cost(cv, mission)
            if cost is not None:
                m = math.sqrt(2) if (dr != 0 and dc != 0) else 1.0
                yield (nr, nc), cost * m

def heuristic(a, b, diagonal=False):
    if diagonal: return max(abs(a[0]-b[0]), abs(a[1]-b[1]))
    return abs(a[0]-b[0]) + abs(a[1]-b[1])

def solve_minimax(start, goal, grid, diagonal=False, mission="custom", depth_limit=7):
    explored = []
    trace = {"type": "Minimax", "max_depth": depth_limit, "nodes_evaluated": 0, "steps": []}
    def max_agent(curr, target, depth, visited):
        explored.append(curr)
        trace["nodes_evaluated"] += 1
        if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "agent": "MAX", "depth": depth})
        if curr == target: return 10000, [curr]
        if depth == 0: return -heuristic(curr, target, diagonal), [curr]
        best_val = -float('inf')
        best_path = []
        for nxt, cost in get_neighbors(curr, grid, diagonal, mission):
            if nxt in visited: continue
            visited.add(nxt)
            min_val, full_p = min_agent(nxt, target, depth - 1, visited, cost)
            visited.remove(nxt)
            if min_val > best_val:
                best_val = min_val
                best_path = [curr] + full_p
        return best_val, best_path

    def min_agent(curr, target, depth, visited, incoming_cost):
        trace["nodes_evaluated"] += 1
        if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "agent": "MIN", "depth": depth})
        if curr == target: return 10000, [curr]
        env_friction_multiplier = 1.0 if (curr[0] + curr[1]) % 2 == 0 else 1.3
        effective_cost = incoming_cost * env_friction_multiplier
        max_val, best_path = max_agent(curr, target, depth, visited)
        return max_val - effective_cost, best_path

    _, final_path = max_agent(tuple(start), tuple(goal), depth_limit, {tuple(start)})
    if not final_path or final_path[-1] != tuple(goal):
        return solve_astar_internal(start, goal, grid, diagonal, mission)
    return final_path, explored, trace

def solve_alphabeta(start, goal, grid, diagonal=False, mission="custom", depth_limit=8):
    explored = []
    trace = {"type": "Alpha-Beta", "max_depth": depth_limit, "nodes_evaluated": 0, "pruned": 0, "steps": []}
    def max_node(curr, target, depth, alpha, beta, visited):
        explored.append(curr)
        trace["nodes_evaluated"] += 1
        if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "agent": "MAX", "alpha": round(alpha,1), "beta": round(beta,1)})
        if curr == target: return 10000, [curr]
        if depth == 0: return -heuristic(curr, target, diagonal), [curr]
        best_val = -float('inf')
        best_path = []
        for nxt, cost in get_neighbors(curr, grid, diagonal, mission):
            if nxt in visited: continue
            visited.add(nxt)
            v, full_p = min_node(nxt, target, depth - 1, alpha, beta, visited, cost)
            visited.remove(nxt)
            if v > best_val:
                best_val = v
                best_path = [curr] + full_p
            alpha = max(alpha, best_val)
            if beta <= alpha: 
                trace["pruned"] += 1
                if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "action": "Pruned (beta <= alpha)"})
                break
        return best_val, best_path

    def min_node(curr, target, depth, alpha, beta, visited, inc_cost):
        trace["nodes_evaluated"] += 1
        if curr == target: return 10000, [curr]
        worst_val = float('inf')
        worst_path = []
        for nxt, cost in get_neighbors(curr, grid, diagonal, mission):
            if nxt in visited: continue
            visited.add(nxt)
            v, full_p = max_node(nxt, target, depth - 1, alpha, beta, visited)
            v_adjusted = v - (inc_cost + cost) * 1.15
            visited.remove(nxt)
            if v_adjusted < worst_val:
                worst_val = v_adjusted
                worst_path = [curr] + full_p
            beta = min(beta, worst_val)
            if beta <= alpha: 
                trace["pruned"] += 1
                if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "action": "Pruned (beta <= alpha)"})
                break
        return worst_val, worst_path

    _, final_path = max_node(tuple(start), tuple(goal), depth_limit, -float('inf'), float('inf'), {tuple(start)})
    if not final_path or final_path[-1] != tuple(goal):
        return solve_astar_internal(start, goal, grid, diagonal, mission)
    return final_path, explored, trace

def solve_backtracking_fc(start, goal, grid, diagonal=False, mission="custom"):
    explored = []
    start_t, goal_t = tuple(start), tuple(goal)
    best_path = []
    min_cost = [float('inf')]
    trace = {"type": "Backtracking", "constraints_checked": 0, "pruned": 0, "steps": []}
    
    def forward_check(curr, remaining_steps, current_accumulated_cost):
        trace["constraints_checked"] += 1
        h = heuristic(curr, goal_t, diagonal)
        if current_accumulated_cost + h >= min_cost[0]: 
            trace["pruned"] += 1
            if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "action": "Pruned (cost bound)"})
            return False
        if h > remaining_steps: 
            trace["pruned"] += 1
            if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "action": "Pruned (horizon)"})
            return False
        return True

    def backtrack(curr, visited, path_acc, cost_acc):
        explored.append(curr)
        if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "action": "Visited"})
        if curr == goal_t:
            if cost_acc < min_cost[0]:
                min_cost[0] = cost_acc
                best_path[:] = list(path_acc)
            return
        if len(path_acc) > 40: return
        neighbors = []
        for nxt, c in get_neighbors(curr, grid, diagonal, mission):
            if nxt not in visited:
                neighbors.append((heuristic(nxt, goal_t, diagonal) + c, nxt, c))
        neighbors.sort(key=lambda x: x[0])
        for _, nxt, c in neighbors:
            if not forward_check(nxt, 40 - len(path_acc), cost_acc + c): continue
            visited.add(nxt)
            path_acc.append(nxt)
            backtrack(nxt, visited, path_acc, cost_acc + c)
            path_acc.pop()
            visited.remove(nxt)

    backtrack(start_t, {start_t}, [start_t], 0.0)
    if not best_path:
        return solve_astar_internal(start, goal, grid, diagonal, mission)
    return best_path, explored, trace

def solve_astar_internal(start, goal, grid, diagonal=False, mission="custom"):
    st, gl = tuple(start), tuple(goal)
    pq = [(0.0, st)]
    came = {st: None}
    g = {st: 0.0}
    expl = []
    trace = {"type": "A*", "nodes_evaluated": 0, "steps": []}
    while pq:
        _, curr = heapq.heappop(pq)
        expl.append(curr)
        trace["nodes_evaluated"] += 1
        if len(trace["steps"]) < 200:
            h_val = heuristic(curr, gl, diagonal)
            trace["steps"].append({"node": curr, "g": round(g[curr],2), "h": round(h_val,2), "f": round(g[curr]+h_val,2)})
        if curr == gl: break
        for nxt, cost in get_neighbors(curr, grid, diagonal, mission):
            ng = g[curr] + cost
            if nxt not in g or ng < g[nxt]:
                g[nxt] = ng
                came[nxt] = curr
                heapq.heappush(pq, (ng + heuristic(nxt, gl, diagonal), nxt))
    p = []
    curr = gl
    if curr in came:
        while curr is not None:
            p.append(curr)
            curr = came[curr]
        p.reverse()
    return p, expl, trace

def solve_pathfinding(algo, start, goal, grid, diagonal=False, mission="custom"):
    start = [max(0, min(GRID_SIZE-1, int(start[0]))), max(0, min(GRID_SIZE-1, int(start[1])))]
    goal = [max(0, min(GRID_SIZE-1, int(goal[0]))), max(0, min(GRID_SIZE-1, int(goal[1])))]
    
    if algo == "Minimax (Lookahead)":
        return solve_minimax(start, goal, grid, diagonal, mission)
    if algo == "Alpha-Beta Pruning":
        return solve_alphabeta(start, goal, grid, diagonal, mission)
    if algo == "Backtracking + FC":
        return solve_backtracking_fc(start, goal, grid, diagonal, mission)
    
    if algo in ["BFS", "DFS"]:
        q = deque([tuple(start)])
        came = {tuple(start): None}
        expl = []
        trace = {"type": algo, "nodes_evaluated": 0, "steps": []}
        while q:
            curr = q.pop() if algo == "DFS" else q.popleft()
            expl.append(curr)
            trace["nodes_evaluated"] += 1
            if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "action": "Popped from frontier"})
            if curr == tuple(goal): break
            for nxt, _ in get_neighbors(curr, grid, diagonal, mission):
                if nxt not in came:
                    came[nxt] = curr
                    q.append(nxt)
        p = []
        curr = tuple(goal)
        if curr in came:
            while curr is not None:
                p.append(curr)
                curr = came[curr]
            p.reverse()
        return p, expl, trace

    if algo == "Greedy Local Search":
        curr = tuple(start)
        p = [curr]
        expl = [curr]
        trace = {"type": "Greedy", "nodes_evaluated": 0, "steps": []}
        while curr != tuple(goal):
            nbs = list(get_neighbors(curr, grid, diagonal, mission))
            if not nbs: break
            nxt = min(nbs, key=lambda x: heuristic(x[0], tuple(goal), diagonal))[0]
            trace["nodes_evaluated"] += len(nbs)
            if len(trace["steps"]) < 100: trace["steps"].append({"node": curr, "chosen_next": nxt, "h": round(heuristic(nxt, tuple(goal), diagonal), 2)})
            if nxt in p: break
            p.append(nxt)
            expl.append(nxt)
            curr = nxt
        return (p if p[-1] == tuple(goal) else []), expl, trace

    return solve_astar_internal(start, goal, grid, diagonal, mission)

def get_telemetry_metrics(path, explored, mission="custom"):
    if not path:
        return {"fuel": 0.0, "battery": 0.0, "visited": len(explored), "eta": 0, "cost": 0.0}
    rate = {"irrigate": 0.3, "harvest": 0.5, "seed": 0.2, "pesticide": 0.15}.get(mission, 0.2)
    cost = sum(cell_cost(farm_map[r][c], mission) or 1.0 for r, c in path[1:])
    steps = max(0, len(path) - 1)
    return {
        "fuel": round(0.7 * steps + 0.4 * cost, 1),
        "battery": round(0.5 * steps + 0.05 * len(explored) + 0.1 * cost, 1),
        "visited": len(explored),
        "eta": round(steps * 0.6 + cost * 0.2, 1),
        "cost": round(cost, 2),
        "payload": round(100 - (steps * rate), 1)
    }

def initialize_grid():
    grid = [[EMPTY for _ in range(GRID_SIZE)] for _ in range(GRID_SIZE)]
    walls = [(2,2), (2,3), (2,4), (3,4), (4,4), (7,8), (8,8), (9,8), (6,2), (6,3)]
    for r, c in walls:
        if in_bounds(r, c): grid[r][c] = OBSTACLE
    surfaces = [
        (1, 1, TERRAIN["mud_light"]), (1, 2, TERRAIN["mud_light"]),
        (8, 2, TERRAIN["mud_deep"]), (8, 3, TERRAIN["mud_deep"]),
        (0, 3, TERRAIN["water"]), (0, 4, TERRAIN["water"]), (1, 4, TERRAIN["water"]),
        (5, 5, TERRAIN["slope"]), (5, 6, TERRAIN["slope"]), (6, 6, TERRAIN["slope"])
    ]
    for r, c, val in surfaces:
        if in_bounds(r, c) and grid[r][c] == EMPTY: grid[r][c] = val
    for _, item in TARGETS.items():
        r, c = item["pos"]
        if in_bounds(r, c): grid[r][c] = item["cell"]
    return grid

farm_map = initialize_grid()

# Fleet State Management
fleet_state = {
    "ground_bot": {"pos": [0, 0], "type": "ground", "battery": 100.0, "wear": 0.0, "emoji": "🤖"},
    "aerial_drone": {"pos": [11, 11], "type": "aerial", "battery": 100.0, "wear": 0.0, "emoji": "🚁"}
}

# In-Memory Database for Mission Analytics and Hardware Diagnostics
mission_history = []

# ──────────────────────────────────────────────────────────────────────
#  WEB FLASK APPLICATION CONTROLLERS
# ──────────────────────────────────────────────────────────────────────

# PRIMARY ROUTE - This serves the HOME/LANDING page first
@app.route("/")
def home():
    """
    Home/Landing Page - User starts here!
    Shows the AgroBot landing page with mission overview.
    User clicks "Launch Dashboard" button to proceed to /dashboard
    """
    return render_template("index.html")


# SECONDARY ROUTE - Dashboard accessible only after clicking button from home
@app.route("/dashboard")
def dashboard():
    """
    AgroBot Dashboard
    """
    return render_template("dashboard.html")

@app.route("/analytics")
def analytics():
    return render_template("analytics.html")

@app.route("/diagnostics")
def diagnostics():
    return render_template("diagnostics.html")



@app.route("/api/algorithms")
def get_algorithms():
    return jsonify(ALGORITHMS_INFO)

@app.route("/api/state", methods=["GET"])
def get_matrix_state():
    return jsonify({
        "grid": farm_map,
        "fleet": fleet_state,
        "gridSize": GRID_SIZE,
        "targets": TARGETS
    })

@app.route("/api/update_cell", methods=["POST"])
def post_update_cell():
    data = request.json or {}
    r, c, val = int(data.get("row", -1)), int(data.get("col", -1)), int(data.get("value", OBSTACLE))
    if in_bounds(r, c):
        farm_map[r][c] = val
    return jsonify({"status": "updated", "grid": farm_map})

@app.route("/api/environment_event", methods=["POST"])
def post_environment_event():
    data = request.json or {}
    event_type = data.get("event", "flood")
    global farm_map
    if event_type == "flood":
        # Convert Mud (10, 11) to Water (12)
        for r in range(GRID_SIZE):
            for c in range(GRID_SIZE):
                if farm_map[r][c] in [10, 11]:
                    farm_map[r][c] = 12
    elif event_type == "drought":
        # Convert Water (12) to Mud Light (10)
        for r in range(GRID_SIZE):
            for c in range(GRID_SIZE):
                if farm_map[r][c] == 12:
                    farm_map[r][c] = 10
    return jsonify({"status": "event_triggered", "grid": farm_map})

@app.route("/api/analytics", methods=["GET"])
def get_analytics():
    return jsonify(mission_history)

@app.route("/api/diagnostics", methods=["GET"])
def get_diagnostics():
    return jsonify(fleet_state)

@app.route("/api/plan", methods=["POST"])
def post_plan_route():
    data = request.json or {}
    algo = data.get("algorithm", "A* Threading")
    start = data.get("start", [0, 0])
    goal = data.get("goal", [9, 3])
    diagonal = bool(data.get("diagonal", False))
    mission = data.get("mission", "custom")
    agent = data.get("agent", "ground_bot")

    global fleet_state
    if agent in fleet_state:
        fleet_state[agent]["pos"] = start[:]
        
    path, explored, trace = solve_pathfinding(algo, start, goal, farm_map, diagonal=diagonal, mission=mission)
    
    telemetry = get_telemetry_metrics(path, explored, mission=mission)
    bayes = run_bayesian_inference(path, farm_map, mission=mission) if path else None
    
    if path:
        if agent in fleet_state:
            fleet_state[agent]["pos"] = list(path[-1])
            # Update diagnostics
            fleet_state[agent]["battery"] = max(0.0, fleet_state[agent]["battery"] - (telemetry["fuel"] * 0.1))
            fleet_state[agent]["wear"] = min(100.0, fleet_state[agent]["wear"] + (len(path) * 0.05))

        # Push to Analytics History
        import datetime
        mission_history.append({
            "timestamp": datetime.datetime.now().isoformat(),
            "agent": agent,
            "mission": mission,
            "algo": algo,
            "path_length": len(path),
            "fuel_est": telemetry["fuel"],
            "efficiency": round(len(path) / max(1, len(explored)) * 100, 1),
            "risk_score": bayes["risk_score"] if bayes else "SAFE"
        })

    return jsonify({
        "path": path,
        "explored": explored,
        "telemetry": telemetry,
        "bayesian": bayes,
        "trace": trace
    })

@app.route("/api/mission_plan", methods=["POST"])
def post_mission_arbitrage():
    data = request.json or {}
    algo = data.get("algorithm", "A* Threading")
    start = data.get("start", [0, 0])
    diagonal = bool(data.get("diagonal", False))
    mission = data.get("mission", "custom")
    wps_raw = data.get("waypoints", [])
    goal_raw = data.get("goal")

    wps = [tuple(item) for item in wps_raw if item]
    if not wps:
        return jsonify({"status": "error", "message": "Void waypoint sequence"}), 400

    remaining = set(wps)
    ordered = []
    curr = tuple(start)
    while remaining:
        nxt = min(remaining, key=lambda p: heuristic(curr, p, diagonal))
        ordered.append(nxt)
        remaining.remove(nxt)
        curr = nxt

    if goal_raw:
        ordered.append(tuple(goal_raw))

    full_path = []
    full_explored = []
    full_traces = []
    curr_loc = start[:]
    
    for leg in ordered:
        p, expl, trace = solve_pathfinding(algo, curr_loc, leg, farm_map, diagonal=diagonal, mission=mission)
        full_explored.extend(expl)
        full_traces.append(trace)
        if not p:
            return jsonify({
                "status": "blocked",
                "message": f"Critical path constraint block at waypoint {leg}",
                "path": full_path,
                "explored": full_explored,
                "telemetry": get_telemetry_metrics(full_path, full_explored, mission=mission)
            })
        if full_path and p and p[0] == full_path[-1]:
            p = p[1:]
        full_path.extend(p)
        curr_loc = list(leg)

    agent = data.get("agent", "ground_bot")
    global fleet_state
    
    telemetry = get_telemetry_metrics(full_path, full_explored, mission=mission)
    bayes = run_bayesian_inference(full_path, farm_map, mission=mission) if full_path else None

    if full_path:
        if agent in fleet_state:
            fleet_state[agent]["pos"] = list(full_path[-1])
            fleet_state[agent]["battery"] = max(0.0, fleet_state[agent]["battery"] - (telemetry["fuel"] * 0.1))
            fleet_state[agent]["wear"] = min(100.0, fleet_state[agent]["wear"] + (len(full_path) * 0.05))
            
        import datetime
        mission_history.append({
            "timestamp": datetime.datetime.now().isoformat(),
            "agent": agent,
            "mission": mission,
            "algo": algo,
            "path_length": len(full_path),
            "fuel_est": telemetry["fuel"],
            "efficiency": round(len(full_path) / max(1, len(full_explored)) * 100, 1),
            "risk_score": bayes["risk_score"] if bayes else "SAFE"
        })

    return jsonify({
        "status": "ok",
        "path": full_path,
        "explored": full_explored,
        "telemetry": telemetry,
        "bayesian": bayes,
        "traces": full_traces
    })

@app.route("/api/reset", methods=["POST"])
def post_reset_matrix():
    global farm_map, fleet_state
    farm_map = initialize_grid()
    for ag in fleet_state:
        fleet_state[ag]["pos"] = [0, 0] if fleet_state[ag]["type"] == "ground" else [11, 11]
    return jsonify({"status": "cleared", "grid": farm_map, "fleet": fleet_state})

if __name__ == "__main__":
    # When you run this, open http://localhost:5001/ (NOT /dashboard)
    # You should see the landing page first!
    app.run(debug=True, port=5001)
