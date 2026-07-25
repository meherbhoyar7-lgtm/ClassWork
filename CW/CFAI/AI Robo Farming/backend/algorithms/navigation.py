"""
Navigation algorithms for farming robot: BFS, DFS, A*, UCS, Greedy
"""
from collections import deque
import heapq
from typing import List, Tuple, Dict, Set, Optional
import math


class Node:
    """Represents a position in the field grid"""
    def __init__(self, x: int, y: int, cost: float = 0, heuristic: float = 0):
        self.x = x
        self.y = y
        self.cost = cost  # g(n) - actual cost from start
        self.heuristic = heuristic  # h(n) - heuristic to goal
        self.parent = None
    
    def __lt__(self, other):
        return (self.cost + self.heuristic) < (other.cost + other.heuristic)
    
    def __eq__(self, other):
        return self.x == other.x and self.y == other.y
    
    def __hash__(self):
        return hash((self.x, self.y))


class FieldGrid:
    """Represents the field as a grid with obstacles"""
    def __init__(self, width: int, height: int, obstacles: Set[Tuple[int, int]] = None):
        self.width = width
        self.height = height
        self.obstacles = obstacles or set()
    
    def is_walkable(self, x: int, y: int) -> bool:
        """Check if a position is within bounds and not an obstacle"""
        return (0 <= x < self.width and 
                0 <= y < self.height and 
                (x, y) not in self.obstacles)
    
    def get_neighbors(self, node: Node) -> List[Node]:
        """Get valid neighboring cells (8-directional movement)"""
        neighbors = []
        # 8 directions: up, down, left, right, and 4 diagonals
        directions = [
            (0, 1), (0, -1), (1, 0), (-1, 0),  # cardinal
            (1, 1), (1, -1), (-1, 1), (-1, -1)  # diagonal
        ]
        
        for dx, dy in directions:
            new_x, new_y = node.x + dx, node.y + dy
            if self.is_walkable(new_x, new_y):
                cost = math.sqrt(2) if dx != 0 and dy != 0 else 1  # diagonal costs sqrt(2)
                neighbors.append(Node(new_x, new_y, node.cost + cost, 0))
                neighbors[-1].parent = node
        
        return neighbors
    
    def euclidean_distance(self, x1: int, y1: int, x2: int, y2: int) -> float:
        """Calculate Euclidean distance heuristic"""
        return math.sqrt((x1 - x2) ** 2 + (y1 - y2) ** 2)
    
    def manhattan_distance(self, x1: int, y1: int, x2: int, y2: int) -> float:
        """Calculate Manhattan distance heuristic"""
        return abs(x1 - x2) + abs(y1 - y2)


class NavigationAlgorithms:
    """Collection of navigation algorithms"""
    
    @staticmethod
    def bfs(grid: FieldGrid, start: Tuple[int, int], goal: Tuple[int, int]) -> List[Tuple[int, int]]:
        """
        Breadth-First Search - finds shortest path in unweighted graphs
        Best for: Uniform cost environments, guaranteed shortest path
        """
        start_node = Node(start[0], start[1])
        goal_node = Node(goal[0], goal[1])
        
        queue = deque([start_node])
        visited = {start_node}
        
        while queue:
            current = queue.popleft()
            
            if current == goal_node:
                return NavigationAlgorithms._reconstruct_path(current)
            
            for neighbor in grid.get_neighbors(current):
                if neighbor not in visited:
                    neighbor.parent = current
                    visited.add(neighbor)
                    queue.append(neighbor)
        
        return []  # No path found
    
    @staticmethod
    def dfs(grid: FieldGrid, start: Tuple[int, int], goal: Tuple[int, int]) -> List[Tuple[int, int]]:
        """
        Depth-First Search - explores deeply before backtracking
        Best for: Memory efficiency, exploring options thoroughly
        """
        start_node = Node(start[0], start[1])
        goal_node = Node(goal[0], goal[1])
        
        stack = [start_node]
        visited = {start_node}
        
        while stack:
            current = stack.pop()
            
            if current == goal_node:
                return NavigationAlgorithms._reconstruct_path(current)
            
            for neighbor in reversed(grid.get_neighbors(current)):
                if neighbor not in visited:
                    neighbor.parent = current
                    visited.add(neighbor)
                    stack.append(neighbor)
        
        return []  # No path found
    
    @staticmethod
    def a_star(grid: FieldGrid, start: Tuple[int, int], goal: Tuple[int, int]) -> List[Tuple[int, int]]:
        """
        A* Search - combines actual cost and heuristic (optimal)
        Best for: Fast pathfinding with guaranteed optimal path
        """
        start_node = Node(start[0], start[1], 0, grid.euclidean_distance(start[0], start[1], goal[0], goal[1]))
        goal_node = Node(goal[0], goal[1])
        
        open_set = [start_node]
        closed_set = set()
        open_dict = {start_node: start_node}
        
        while open_set:
            current = heapq.heappop(open_set)
            open_dict.pop(current, None)
            
            if current == goal_node:
                return NavigationAlgorithms._reconstruct_path(current)
            
            closed_set.add(current)
            
            for neighbor in grid.get_neighbors(current):
                if neighbor in closed_set:
                    continue
                
                new_cost = current.cost + (math.sqrt(2) if neighbor.x != current.x and neighbor.y != current.y else 1)
                neighbor.heuristic = grid.euclidean_distance(neighbor.x, neighbor.y, goal[0], goal[1])
                neighbor.cost = new_cost
                neighbor.parent = current
                
                if neighbor not in open_dict:
                    heapq.heappush(open_set, neighbor)
                    open_dict[neighbor] = neighbor
        
        return []  # No path found
    
    @staticmethod
    def uniform_cost_search(grid: FieldGrid, start: Tuple[int, int], goal: Tuple[int, int]) -> List[Tuple[int, int]]:
        """
        Uniform Cost Search - expands nodes with lowest actual cost
        Best for: Weighted graphs where costs vary, optimal solution needed
        """
        start_node = Node(start[0], start[1], 0)
        goal_node = Node(goal[0], goal[1])
        
        open_set = [start_node]
        closed_set = set()
        
        while open_set:
            current = heapq.heappop(open_set)
            
            if current == goal_node:
                return NavigationAlgorithms._reconstruct_path(current)
            
            if current in closed_set:
                continue
            
            closed_set.add(current)
            
            for neighbor in grid.get_neighbors(current):
                if neighbor not in closed_set:
                    neighbor.cost = current.cost + (math.sqrt(2) if neighbor.x != current.x and neighbor.y != current.y else 1)
                    neighbor.parent = current
                    heapq.heappush(open_set, neighbor)
        
        return []  # No path found
    
    @staticmethod
    def greedy_best_first(grid: FieldGrid, start: Tuple[int, int], goal: Tuple[int, int]) -> List[Tuple[int, int]]:
        """
        Greedy Best-First Search - only uses heuristic (fast but not optimal)
        Best for: Speed, approximate solutions when optimality not required
        """
        start_node = Node(start[0], start[1], 0, grid.euclidean_distance(start[0], start[1], goal[0], goal[1]))
        goal_node = Node(goal[0], goal[1])
        
        open_set = [start_node]
        closed_set = set()
        
        while open_set:
            current = heapq.heappop(open_set)
            
            if current == goal_node:
                return NavigationAlgorithms._reconstruct_path(current)
            
            if current in closed_set:
                continue
            
            closed_set.add(current)
            
            for neighbor in grid.get_neighbors(current):
                if neighbor not in closed_set:
                    neighbor.heuristic = grid.euclidean_distance(neighbor.x, neighbor.y, goal[0], goal[1])
                    neighbor.parent = current
                    heapq.heappush(open_set, neighbor)
        
        return []  # No path found
    
    @staticmethod
    def _reconstruct_path(node: Node) -> List[Tuple[int, int]]:
        """Reconstruct path from start to current node"""
        path = []
        current = node
        while current:
            path.append((current.x, current.y))
            current = current.parent
        return list(reversed(path))
