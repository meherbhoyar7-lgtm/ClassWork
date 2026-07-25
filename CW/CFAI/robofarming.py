from flask import Flask, render_template
import heapq
from collections import deque
from math import sqrt

app = Flask(__name__, template_folder='.')

GRID_SIZE = 4
OBSTACLES = [(1, 0), (1, 1), (2, 0)]
START = (0, 0)
GOAL = (GRID_SIZE - 1, GRID_SIZE - 1)
directions = [(0, 1, '→ Right'), (1, 0, '↓ Down'), (0, -1, '← Left'), (-1, 0, '↑ Up')]


def is_valid(x, y):
    return 0 <= x < GRID_SIZE and 0 <= y < GRID_SIZE and (x, y) not in OBSTACLES


def heuristic(a, b):
    return abs(a[0] - b[0]) + abs(a[1] - b[1])


def get_move_desc(prev, curr):
    dx = curr[0] - prev[0]
    dy = curr[1] - prev[1]
    for ddx, ddy, name in directions:
        if ddx == dx and ddy == dy:
            return name
    return f"({dx},{dy})"


def build_moves(path):
    if len(path) < 2:
        return []
    moves = []
    for i in range(1, len(path)):
        prev = path[i - 1]
        curr = path[i]
        move_desc = get_move_desc(prev, curr)
        moves.append(f"({prev[0]},{prev[1]}) {move_desc} ({curr[0]},{curr[1]})")
    return moves


def bfs_path(start, goal):
    queue = deque([start])
    visited = set([start])
    parent = {start: None}
    while queue:
        current = queue.popleft()
        if current == goal:
            path = []
            while current:
                path.append(current)
                current = parent[current]
            path.reverse()
            return path
        for dx, dy, _ in directions:
            nx, ny = current[0] + dx, current[1] + dy
            neigh = (nx, ny)
            if is_valid(nx, ny) and neigh not in visited:
                visited.add(neigh)
                queue.append(neigh)
                parent[neigh] = current
    return []


def dfs_path(start, goal):
    stack = [start]
    visited = set([start])
    parent = {start: None}
    while stack:
        current = stack.pop()
        if current == goal:
            path = []
            while current:
                path.append(current)
                current = parent[current]
            path.reverse()
            return path
        for dx, dy, _ in directions:
            nx, ny = current[0] + dx, current[1] + dy
            neigh = (nx, ny)
            if is_valid(nx, ny) and neigh not in visited:
                visited.add(neigh)
                stack.append(neigh)
                parent[neigh] = current
    return []


def ucs_path(start, goal):
    pq = [(0, start)]
    g_costs = {start: 0}
    parent = {start: None}
    while pq:
        cost, current = heapq.heappop(pq)
        if current == goal:
            path = []
            while current:
                path.append(current)
                current = parent[current]
            path.reverse()
            moves = []
            cumulative = 0
            for i in range(1, len(path)):
                prev = path[i - 1]
                curr = path[i]
                dx, dy = curr[0] - prev[0], curr[1] - prev[1]
                step_cost = 1 if (dx, dy) in [(0, 1), (1, 0)] else 2
                cumulative += step_cost
                move_desc = get_move_desc(prev, curr)
                moves.append(f"({prev[0]},{prev[1]}) {move_desc} ({curr[0]},{curr[1]}) [Step:{step_cost}] Cum:{cumulative}")
            return path, g_costs[goal], moves
        for dx, dy, _ in directions:
            nx, ny = current[0] + dx, current[1] + dy
            if is_valid(nx, ny):
                step_cost = 1 if (dx, dy) in [(0, 1), (1, 0)] else 2
                new_cost = g_costs[current] + step_cost
                neigh = (nx, ny)
                if neigh not in g_costs or new_cost < g_costs[neigh]:
                    g_costs[neigh] = new_cost
                    parent[neigh] = current
                    heapq.heappush(pq, (new_cost, neigh))
    return [], 0, []


def a_star_path(start, goal):
    pq = [(0, start)]
    g_costs = {start: 0}
    f_costs = {start: heuristic(start, goal)}
    parent = {start: None}
    while pq:
        _, current = heapq.heappop(pq)
        if current == goal:
            path = []
            while current:
                path.append(current)
                current = parent[current]
            path.reverse()
            moves = []
            cumulative = 0
            for i in range(1, len(path)):
                prev = path[i - 1]
                curr = path[i]
                dx, dy = curr[0] - prev[0], curr[1] - prev[1]
                step_cost = 1 if (dx, dy) in [(0, 1), (1, 0)] else 2
                cumulative += step_cost
                move_desc = get_move_desc(prev, curr)
                moves.append(f"({prev[0]},{prev[1]}) {move_desc} ({curr[0]},{curr[1]}) [Step:{step_cost}] Cum:{cumulative}")
            return path, g_costs[goal], moves
        for dx, dy, _ in directions:
            nx, ny = current[0] + dx, current[1] + dy
            if is_valid(nx, ny):
                step_cost = 1 if (dx, dy) in [(0, 1), (1, 0)] else 2
                new_g_cost = g_costs[current] + step_cost
                neigh = (nx, ny)
                if neigh not in g_costs or new_g_cost < g_costs[neigh]:
                    g_costs[neigh] = new_g_cost
                    f_costs[neigh] = new_g_cost + heuristic(neigh, goal)
                    parent[neigh] = current
                    heapq.heappush(pq, (f_costs[neigh], neigh))
    return [], 0, []


def greedy_path(start, goal):
    pq = [(heuristic(start, goal), start)]
    parent = {start: None}
    while pq:
        _, current = heapq.heappop(pq)
        if current == goal:
            path = []
            while current:
                path.append(current)
                current = parent[current]
            path.reverse()
            return path, len(path) - 1, build_moves(path)
        for dx, dy, _ in directions:
            nx, ny = current[0] + dx, current[1] + dy
            neigh = (nx, ny)
            if is_valid(nx, ny) and neigh not in parent:
                parent[neigh] = current
                h_cost = heuristic(neigh, goal)
                heapq.heappush(pq, (h_cost, neigh))
    return [], 0, []


bfs_path_data = bfs_path(START, GOAL)
dfs_path_data = dfs_path(START, GOAL)
ucs_path_data, ucs_cost, ucs_moves = ucs_path(START, GOAL)
a_star_data, a_star_cost, a_star_moves = a_star_path(START, GOAL)
greedy_path_data, greedy_steps, greedy_moves = greedy_path(START, GOAL)

ALGORITHMS = {
    'bfs': {'path': bfs_path_data, 'steps': len(bfs_path_data), 'moves': build_moves(bfs_path_data)},
    'dfs': {'path': dfs_path_data, 'steps': len(dfs_path_data), 'moves': build_moves(dfs_path_data)},
    'ucs': {'path': ucs_path_data, 'steps': len(ucs_path_data), 'cost': ucs_cost, 'moves': ucs_moves},
    'astar': {'path': a_star_data, 'steps': len(a_star_data), 'cost': a_star_cost, 'moves': a_star_moves},
    'greedy': {'path': greedy_path_data, 'steps': greedy_steps, 'moves': greedy_moves}
}

@app.route("/")
def home():
    return render_template("index.html",
                           grid_size=GRID_SIZE,
                           algorithms=ALGORITHMS,
                           obstacles=OBSTACLES,
                           start=START,
                           goal=GOAL,
                           directions=directions)

if __name__ == "__main__":
    app.run(debug=True, port=5001)
