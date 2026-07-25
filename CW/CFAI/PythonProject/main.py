from flask import Flask, render_template

app = Flask(__name__)

GRID_SIZE = 4
START = (0, 0)
GOAL = (GRID_SIZE - 1, GRID_SIZE - 1)

def generate_path():
    path = [START]
    current = list(START)

    while tuple(current) != GOAL:
        if current[0] < GOAL[0]:
            current[0] += 1
        elif current[1] < GOAL[1]:
            current[1] += 1
        path.append(tuple(current))

    return path

@app.route('/')
def index():
    path = generate_path()
    return render_template('index.html', path=path, grid_size=GRID_SIZE)

if __name__ == '__main__':
    app.run(debug=True, port=5001)
