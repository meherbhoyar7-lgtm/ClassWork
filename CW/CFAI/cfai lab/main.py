from flask import Flask, render_template, jsonify
import heapq
import random

app = Flask(__name__)

ROWS = 12
COLS = 12

# ---------------------------
# FARM GRID
# ---------------------------

grid = [[0 for _ in range(COLS)] for _ in range(ROWS)]

obstacles = [
    (2,3),(2,4),(2,5),
    (3,5),(4,5),
    (6,2),(6,3),
    (7,8),(8,8),(9,8)
]

water = [(0,3),(0,4),(1,4)]
mud = [(1,1),(1,2),(8,2),(8,3)]
crops = [(5,5),(5,6),(6,6)]

for r,c in obstacles:
    grid[r][c] = 1

start = (0,0)
goal = (11,11)

# ---------------------------
# A* ALGORITHM
# ---------------------------

def heuristic(a,b):
    return abs(a[0]-b[0]) + abs(a[1]-b[1])

def astar():

    pq = []
    heapq.heappush(pq,(0,start))

    came = {}
    gscore = {start:0}

    while pq:

        _, current = heapq.heappop(pq)

        if current == goal:

            path = []

            while current in came:
                path.append(current)
                current = came[current]

            path.append(start)

            return path[::-1]

        r,c = current

        for dr,dc in [(1,0),(-1,0),(0,1),(0,-1)]:

            nr,nc = r+dr,c+dc

            if 0<=nr<ROWS and 0<=nc<COLS:

                if (nr,nc) in obstacles:
                    continue

                tentative = gscore[current]+1

                if (nr,nc) not in gscore or tentative < gscore[(nr,nc)]:

                    came[(nr,nc)] = current
                    gscore[(nr,nc)] = tentative

                    f = tentative + heuristic((nr,nc),goal)

                    heapq.heappush(pq,(f,(nr,nc)))

    return []

# ---------------------------
# MINIMAX
# ---------------------------

def minimax(depth,maximizing):

    if depth == 0:
        return random.randint(1,100)

    if maximizing:

        best = -999

        for _ in range(3):
            best = max(best,minimax(depth-1,False))

        return best

    else:

        best = 999

        for _ in range(3):
            best = min(best,minimax(depth-1,True))

        return best

# ---------------------------
# ROUTES
# ---------------------------

@app.route('/')
def home():
    return render_template("index.html")

@app.route('/run_astar')
def run_astar():

    path = astar()

    return jsonify({
        "path": path,
        "length": len(path)
    })

@app.route('/run_minimax')
def run_minimax():

    score = minimax(4,True)

    decision = "Harvest"

    if score > 60:
        decision = "Harvest"
    elif score > 30:
        decision = "Irrigate"
    else:
        decision = "Wait"

    return jsonify({
        "score": score,
        "decision": decision
    })

if __name__ == "__main__":
   app.run(debug=True, port=8080) 