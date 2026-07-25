
grid = [
    [0, 0, 0],
    [1, 1, 0],
    [0, 0, 0]
]
start = (0, 0)
goal = (2, 2)

stack = [start]
visited = {start}
parent = {start: None}

while stack:
    x, y = stack.pop()

    if (x, y) == goal:
        break

    for dx, dy in [(0, 1), (1, 0), (0, -1), (-1, 0)]:
        nx, ny = x + dx, y + dy
        if (0 <= nx < 3 and 0 <= ny < 3 and
                grid[nx][ny] == 0 and (nx, ny) not in visited):
            stack.append((nx, ny))
            visited.add((nx, ny))
            parent[(nx, ny)] = (x, y)

path = []
node = goal
while node:
    path.append(node)
    node = parent.get(node)
path.reverse()
print("Stack BFS Path:", path)
