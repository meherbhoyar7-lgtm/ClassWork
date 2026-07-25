from flask import Flask, request, jsonify, render_template
import random
import heapq
import math
import time
from collections import deque
import requests

app = Flask(__name__, template_folder="templates")

# ─────────────────────────────────────────────────
# CELL TYPES
# ─────────────────────────────────────────────────
CELL_EMPTY = 0
CELL_OBSTACLE = 1
CELL_CROP = 2
CELL_WATER = 3
CELL_SOIL_WET = 4
CELL_SOIL_DRY = 5
CELL_CHARGING = 6

# Task Types
TASK_IRRIGATION = "irrigation"
TASK_HARVESTING = "harvesting"
TASK_CROP_CUTTING = "crop_cutting"
TASK_WATERING = "watering"
TASK_SPRAYING = "spraying"
TASK_FERTILIZING = "fertilizing"


# ─────────────────────────────────────────────────
# HEURISTICS
# ─────────────────────────────────────────────────
def manhattan(a, b):
    return abs(a[0] - b[0]) + abs(a[1] - b[1])


def euclidean(a, b):
    return math.sqrt((a[0] - b[0]) ** 2 + (a[1] - b[1]) ** 2)


HEURISTICS = {
    "manhattan": manhattan,
    "euclidean": euclidean,
}


# ─────────────────────────────────────────────────
# GRID HELPERS
# ─────────────────────────────────────────────────
def get_neighbors(pos, grid, allow_diagonal=True):
    rows, cols = len(grid), len(grid[0])
    r, c = pos
    dirs = [(-1, 0), (1, 0), (0, -1), (0, 1)]
    if allow_diagonal:
        dirs += [(-1, -1), (-1, 1), (1, -1), (1, 1)]
    neighbors = []
    for dr, dc in dirs:
        nr, nc = r + dr, c + dc
        if 0 <= nr < rows and 0 <= nc < cols and grid[nr][nc] != CELL_OBSTACLE:
            cost = math.sqrt(2) if (dr != 0 and dc != 0) else 1.0
            cell = grid[nr][nc]
            if cell == CELL_WATER:
                cost *= 1.5
            if cell == CELL_SOIL_WET:
                cost *= 1.2
            if cell == CELL_SOIL_DRY:
                cost *= 0.9
            neighbors.append(((nr, nc), cost))
    return neighbors


def reconstruct_path(came_from, current):
    path = [current]
    while current in came_from:
        current = came_from[current]
        path.append(current)
    return list(reversed(path))


# ─────────────────────────────────────────────────
# PATHFINDING ALGORITHMS
# ─────────────────────────────────────────────────

def astar(grid, start, goal, heuristic="manhattan", allow_diagonal=True):
    h = HEURISTICS.get(heuristic, manhattan)
    open_set = [(h(start, goal), 0, start)]
    came_from = {}
    g_score = {start: 0}
    visited = set()
    expanded = []

    while open_set:
        f, g, current = heapq.heappop(open_set)
        if current in visited:
            continue
        visited.add(current)
        expanded.append(current)
        if current == goal:
            return reconstruct_path(came_from, current), expanded, g
        for nb, cost in get_neighbors(current, grid, allow_diagonal):
            ng = g + cost
            if ng < g_score.get(nb, float('inf')):
                g_score[nb] = ng
                came_from[nb] = current
                heapq.heappush(open_set, (ng + h(nb, goal), ng, nb))
    return [], expanded, float('inf')


def ucs(grid, start, goal, allow_diagonal=True):
    open_set = [(0, start)]
    came_from = {}
    g_score = {start: 0}
    visited = set()
    expanded = []

    while open_set:
        g, current = heapq.heappop(open_set)
        if current in visited:
            continue
        visited.add(current)
        expanded.append(current)
        if current == goal:
            return reconstruct_path(came_from, current), expanded, g
        for nb, cost in get_neighbors(current, grid, allow_diagonal):
            ng = g + cost
            if ng < g_score.get(nb, float('inf')):
                g_score[nb] = ng
                came_from[nb] = current
                heapq.heappush(open_set, (ng, nb))
    return [], expanded, float('inf')


def bfs(grid, start, goal, allow_diagonal=True):
    queue = deque([start])
    came_from = {start: None}
    expanded = []

    while queue:
        current = queue.popleft()
        expanded.append(current)
        if current == goal:
            path = []
            while current is not None:
                path.append(current)
                current = came_from[current]
            return list(reversed(path)), expanded, len(path) - 1
        for nb, _ in get_neighbors(current, grid, allow_diagonal):
            if nb not in came_from:
                came_from[nb] = current
                queue.append(nb)
    return [], expanded, float('inf')


def dfs(grid, start, goal, allow_diagonal=True, max_depth=500):
    stack = [(start, [start])]
    visited = set()
    expanded = []

    while stack:
        current, path = stack.pop()
        if current in visited:
            continue
        visited.add(current)
        expanded.append(current)
        if current == goal:
            return path, expanded, len(path) - 1
        if len(path) < max_depth:
            for nb, _ in get_neighbors(current, grid, allow_diagonal):
                if nb not in visited:
                    stack.append((nb, path + [nb]))
    return [], expanded, float('inf')


def greedy_bfs(grid, start, goal, heuristic="manhattan", allow_diagonal=True):
    h = HEURISTICS.get(heuristic, manhattan)
    open_set = [(h(start, goal), start)]
    came_from = {}
    visited = set()
    expanded = []

    while open_set:
        _, current = heapq.heappop(open_set)
        if current in visited:
            continue
        visited.add(current)
        expanded.append(current)
        if current == goal:
            return reconstruct_path(came_from, current), expanded, 0
        for nb, cost in get_neighbors(current, grid, allow_diagonal):
            if nb not in visited:
                came_from[nb] = current
                heapq.heappush(open_set, (h(nb, goal), nb))
    return [], expanded, float('inf')


# ─────────────────────────────────────────────────
# WEATHER SYSTEM
# ─────────────────────────────────────────────────
class WeatherSystem:
    def __init__(self):
        self.weather = "sunny"
        self.temp = 25
        self.humidity = 60
        self.soil_moisture = 45
        self.wind_speed = 5
        self.rain_prob = 20

    def update(self):
        conditions = ["sunny", "cloudy", "rainy", "windy", "stormy"]
        weights = [40, 30, 15, 10, 5]
        self.weather = random.choices(conditions, weights=weights)[0]

        self.temp = round(random.uniform(15, 40), 1)
        self.humidity = round(random.uniform(30, 95), 1)
        self.wind_speed = round(random.uniform(0, 50), 1)
        self.rain_prob = random.randint(10, 80)

        if self.weather == "rainy":
            self.soil_moisture = min(100, self.soil_moisture + random.uniform(10, 25))
        else:
            self.soil_moisture = max(20, self.soil_moisture - random.uniform(2, 8))

        self.soil_moisture = round(self.soil_moisture, 1)

    def get_data(self):
        return {
            "weather": self.weather,
            "temp": self.temp,
            "humidity": self.humidity,
            "soil_moisture": self.soil_moisture,
            "wind_speed": self.wind_speed,
            "rain_probability": self.rain_prob,
            "recommendations": self.get_recommendations()
        }

    def get_recommendations(self):
        recs = []
        if self.weather == "rainy":
            recs.append("✓ Rain detected - irrigation not needed")
        if self.weather == "windy" and self.wind_speed > 25:
            recs.append("⚠ High wind - avoid spraying")
        if self.temp > 35:
            recs.append("🔥 Heat stress - increase watering")
        if self.humidity > 80:
            recs.append("💧 High humidity - fungal disease risk")
        if self.soil_moisture < 30:
            recs.append("🚜 Soil dry - start irrigation")
        if self.soil_moisture > 75:
            recs.append("💦 Soil saturated - delay watering")
        return recs if recs else ["✓ All conditions optimal"]


weather_system = WeatherSystem()


# ─────────────────────────────────────────────────
# ROUTES
# ─────────────────────────────────────────────────

@app.route('/')
def index():
    return render_template("index.html")


@app.route('/api/weather')
def get_weather():
    weather_system.update()
    return jsonify(weather_system.get_data())


@app.route('/api/algorithms')
def get_algorithms():
    return jsonify({
        "algorithms": [
            {"name": "A*", "id": "astar", "description": "Optimal with heuristic", "color": "#2ecc71"},
            {"name": "UCS", "id": "ucs", "description": "Uniform cost search", "color": "#3498db"},
            {"name": "DFS", "id": "dfs", "description": "Depth-first search", "color": "#9b59b6"},
            {"name": "BFS", "id": "bfs", "description": "Breadth-first search", "color": "#e74c3c"},
            {"name": "Greedy BFS", "id": "greedy_bfs", "description": "Fast heuristic", "color": "#f39c12"},
        ]
    })


@app.route('/api/tasks')
def get_tasks():
    return jsonify({
        "tasks": [
            {"name": "Irrigation", "id": "irrigation", "icon": "💧", "color": "#3498db"},
            {"name": "Harvesting", "id": "harvesting", "icon": "🌾", "color": "#f39c12"},
            {"name": "Crop Cutting", "id": "crop_cutting", "icon": "✂️", "color": "#e74c3c"},
            {"name": "Watering", "id": "watering", "icon": "💦", "color": "#1abc9c"},
            {"name": "Spraying", "id": "spraying", "icon": "🌫️", "color": "#9b59b6"},
            {"name": "Fertilizing", "id": "fertilizing", "icon": "🧪", "color": "#16a085"},
        ]
    })


@app.route('/api/geocode', methods=['POST'])
def geocode():
    data = request.json or {}
    location = data.get('location', '')

    try:
        response = requests.get(
            f'https://nominatim.openstreetmap.org/search?q={location}&format=json&limit=1',
            headers={'User-Agent': 'FarmBotAI/1.0'}
        )

        if response.json():
            result = response.json()[0]
            return jsonify({
                "success": True,
                "lat": float(result['lat']),
                "lon": float(result['lon']),
                "name": result['display_name'],
            })
        else:
            return jsonify({"success": False, "error": "Location not found"}), 404
    except Exception as e:
        return jsonify({"success": False, "error": str(e)}), 500


@app.route('/api/navigate', methods=['POST'])
def navigate():
    data = request.json or {}

    grid = data.get('grid', [])
    start = tuple(data.get('start', [0, 0]))
    goal = tuple(data.get('goal', [19, 19]))
    algorithm = data.get('algorithm', 'astar')
    heuristic = data.get('heuristic', 'manhattan')
    diagonal = data.get('diagonal', True)
    task = data.get('task', 'irrigation')

    algo_list = ['astar', 'ucs', 'bfs', 'dfs', 'greedy_bfs']

    if not grid or algorithm not in algo_list:
        return jsonify({"error": "Invalid request"}), 400

    t0 = time.perf_counter()

    try:
        if algorithm == 'astar':
            path, expanded, cost = astar(grid, start, goal, heuristic, diagonal)
        elif algorithm == 'ucs':
            path, expanded, cost = ucs(grid, start, goal, diagonal)
        elif algorithm == 'bfs':
            path, expanded, cost = bfs(grid, start, goal, diagonal)
        elif algorithm == 'dfs':
            path, expanded, cost = dfs(grid, start, goal, diagonal)
        elif algorithm == 'greedy_bfs':
            path, expanded, cost = greedy_bfs(grid, start, goal, heuristic, diagonal)
    except Exception as e:
        return jsonify({"error": str(e)}), 500

    elapsed = time.perf_counter() - t0

    return jsonify({
        "path": [list(p) for p in path],
        "expanded": [list(p) for p in expanded],
        "cost": round(cost, 2) if cost != float('inf') else -1,
        "path_length": len(path),
        "nodes_expanded": len(expanded),
        "time_ms": round(elapsed * 1000, 3),
        "efficiency": round(len(path) / max(len(expanded), 1) * 100, 1),
        "algorithm": algorithm,
        "task": task,
        "found": len(path) > 0,
        "battery": round(100 - (len(path) * 0.5), 1)
    })


@app.route('/api/compare', methods=['POST'])
def compare():
    data = request.json or {}

    grid = data.get('grid', [])
    start = tuple(data.get('start', [0, 0]))
    goal = tuple(data.get('goal', [19, 19]))
    algorithms = data.get('algorithms', ['astar', 'bfs', 'ucs'])
    heuristic = data.get('heuristic', 'manhattan')
    diagonal = data.get('diagonal', True)

    results = []
    algo_functions = {
        'astar': lambda: astar(grid, start, goal, heuristic, diagonal),
        'ucs': lambda: ucs(grid, start, goal, diagonal),
        'bfs': lambda: bfs(grid, start, goal, diagonal),
        'dfs': lambda: dfs(grid, start, goal, diagonal),
        'greedy_bfs': lambda: greedy_bfs(grid, start, goal, heuristic, diagonal)
    }

    for algo in algorithms:
        if algo not in algo_functions:
            continue
        t0 = time.perf_counter()
        try:
            path, expanded, cost = algo_functions[algo]()
        except:
            path, expanded, cost = [], [], float('inf')

        elapsed = time.perf_counter() - t0
        results.append({
            "algorithm": algo,
            "path_length": len(path),
            "nodes_expanded": len(expanded),
            "cost": round(cost, 2) if cost != float('inf') else -1,
            "time_ms": round(elapsed * 1000, 3),
            "found": len(path) > 0
        })

    return jsonify({"results": results})


@app.route('/api/generate-farm', methods=['POST'])
def generate_farm():
    data = request.json or {}

    rows = data.get('rows', 20)
    cols = data.get('cols', 20)
    difficulty = data.get('difficulty', 'medium')

    grid = [[CELL_EMPTY] * cols for _ in range(rows)]

    obstacle_ratio = {"easy": 0.08, "medium": 0.12, "hard": 0.18}
    crop_ratio = {"easy": 0.20, "medium": 0.15, "hard": 0.10}

    ratio = obstacle_ratio.get(difficulty, 0.12)
    for _ in range(int(rows * cols * ratio)):
        r, c = random.randint(0, rows - 1), random.randint(0, cols - 1)
        grid[r][c] = CELL_OBSTACLE

    ratio = crop_ratio.get(difficulty, 0.15)
    for _ in range(int(rows * cols * ratio)):
        r, c = random.randint(0, rows - 1), random.randint(0, cols - 1)
        if grid[r][c] == CELL_EMPTY:
            grid[r][c] = CELL_CROP

    for _ in range(int(rows * cols * 0.05)):
        r, c = random.randint(0, rows - 1), random.randint(0, cols - 1)
        if grid[r][c] == CELL_EMPTY:
            grid[r][c] = CELL_WATER

    for _ in range(int(rows * cols * 0.08)):
        r, c = random.randint(0, rows - 1), random.randint(0, cols - 1)
        if grid[r][c] == CELL_EMPTY:
            grid[r][c] = CELL_SOIL_DRY

    for _ in range(int(rows * cols * 0.06)):
        r, c = random.randint(0, rows - 1), random.randint(0, cols - 1)
        if grid[r][c] == CELL_EMPTY:
            grid[r][c] = CELL_SOIL_WET

    grid[0][0] = CELL_EMPTY
    grid[rows - 1][cols - 1] = CELL_WATER

    return jsonify({"grid": grid, "rows": rows, "cols": cols, "difficulty": difficulty})


if __name__ == "__main__":
    print("🚜 FarmBot AI Server running at http://127.0.0.1:5000")
    app.run(debug=True, port=5000)