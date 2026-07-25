from collections import deque
grid = [[0,0,0],
        [0,0,0],
        [0,0,0]]
start = (0,0)
goal = (2,2)
queue = deque([start])
visited = {start}
parent = {start: None}
while queue:
    x, y = queue.popleft()
    if (x, y) == goal:
        break
    for dx, dy in [(0,1),(1,0),(0,-1),(-1,0)]:
        nx, ny = x+dx, y+dy
        if 0 <= nx < 3 and 0 <= ny < 3 and grid[nx][ny] == 0 and (nx,ny) not in visited:
            queue.append((nx,ny))
            visited.add((nx,ny))
            parent[(nx,ny)] = (x,y)
path = []
node = goal
while node:
    path.append(node)
    node = parent[node]
path.reverse()
print("BFS Path:", path)