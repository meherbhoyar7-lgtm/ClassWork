grid = [
    [0,0,0],
    [1,1,0],
    [0,0,0]
]
start = (0,0)
goal = (2,2)
visited = set()

def dfs(x, y, path):
    if x < 0 or x >= 3 or y < 0 or y >= 3:
        return None
    if grid[x][y] == 1 or (x,y) in visited:
        return None
    path.append((x,y))
    visited.add((x,y))
    if (x,y) == goal:
        return path
    for dx, dy in [(0,1),(1,0),(0,-1),(-1,0)]:
        result = dfs(x+dx, y+dy, path)
        if result:
            return result
    path.pop()
    return None

result = dfs(0,0,[])
print("DFS Path:", result)