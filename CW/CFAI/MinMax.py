# Terminal utility values
terminal_values = {
    'A': 3,
    'B': 5,
    'C': 2,
    'D': 9
}

# Game Tree
game_tree = {
    'S': ['A1', 'A2'],  # Root node
    'A1': ['A', 'B'],  # MIN level
    'A2': ['C', 'D']
}


# MINIMAX-DECISION(state)
def minimax_decision(state):
    # Return MAX-VALUE(state)
    return max_value(state)


# MAX-VALUE(state)
def max_value(state):
    # TERMINAL-TEST(state)
    if state in terminal_values:
        return terminal_values[state]

    v = float('-inf')

    # for each successor
    for s in game_tree[state]:
        v = max(v, min_value(s))

    return v


# MIN-VALUE(state)
def min_value(state):
    # TERMINAL-TEST(state)
    if state in terminal_values:
        return terminal_values[state]

    v = float('inf')

    # for each successor
    for s in game_tree[state]:
        v = min(v, max_value(s))

    return v


# Driver Code
result = minimax_decision('S')

print("Optimal Value =", result)

Value = 3

# Warehouse Grid
grid = [
    [1, 2, 3],
    [2, 1, 5],
    [1, 4, 1]
]

rows = len(grid)
cols = len(grid[0])

# Start Position
start = (0, 0)

# Goal Position
goal = (2, 2)

# Enemy Robot Position
enemy = (1, 2)

# Possible Moves
moves = [(1, 0), (0, 1)]  # Down, Right


# Utility Function
def utility(position):
    # Goal reached
    if position == goal:
        return 100

    # Enemy reached
    if position == enemy:
        return -50

    x, y = position

    # Lower cost gives higher utility
    return 10 - grid[x][y]


# TERMINAL TEST
def terminal_test(position, depth):
    # Goal reached
    if position == goal:
        return True

    # Enemy reached
    if position == enemy:
        return True

    # Depth limit reached
    if depth == 0:
        return True

    return False


# MAX-VALUE(state)
def max_value(position, depth):
    # TERMINAL-TEST(state)
    if terminal_test(position, depth):
        return utility(position)

    v = float('-inf')

    x, y = position

    # for each successor
    for dx, dy in moves:

        nx = x + dx
        ny = y + dy

        # valid move
        if 0 <= nx < rows and 0 <= ny < cols:
            v = max(v,
                    min_value((nx, ny), depth - 1))

    return v


# MIN-VALUE(state)
def min_value(position, depth):
    # TERMINAL-TEST(state)
    if terminal_test(position, depth):
        return utility(position)

    v = float('inf')

    x, y = position

    # for each successor
    for dx, dy in moves:

        nx = x + dx
        ny = y + dy

        # valid move
        if 0 <= nx < rows and 0 <= ny < cols:
            v = min(v,
                    max_value((nx, ny), depth - 1))

    return v


# MINIMAX-DECISION(state)
def minimax_decision(start, depth):
    # Return MAX-VALUE(state)
    return max_value(start, depth)


# Search Depth
depth = 3
# Run Minimax
result = minimax_decision(start, depth)
print("Optimal Utility Value:", result)

Value: 6


# Terminal utility values
terminal_values = {
    'A': 3,
    'B': 5,
    'C': 2,
    'D': 9
}

# Game Tree
game_tree = {
    'S': ['A1', 'A2'],  # Root node
    'A1': ['A', 'B'],  # MIN level
    'A2': ['C', 'D']
}


# ALPHA-BETA-SEARCH(state)
def alpha_beta_search(state):
    # Initial alpha = -infinity
    alpha = float('-inf')

    # Initial beta = +infinity
    beta = float('inf')

    return max_value(state, alpha, beta)


# MAX-VALUE(state, alpha, beta)
def max_value(state, alpha, beta):
    # TERMINAL-TEST(state)
    if state in terminal_values:
        return terminal_values[state]

    v = float('-inf')

    # for each successor
    for s in game_tree[state]:

        v = max(v, min_value(s, alpha, beta))

        # Beta cutoff
        if v >= beta:
            return v

        # Update alpha
        alpha = max(alpha, v)

    return v


# MIN-VALUE(state, alpha, beta)
def min_value(state, alpha, beta):
    # TERMINAL-TEST(state)
    if state in terminal_values:
        return terminal_values[state]

    v = float('inf')

    # for each successor
    for s in game_tree[state]:

        v = min(v, max_value(s, alpha, beta))

        # Alpha cutoff
        if v <= alpha:
            return v

        # Update beta
        beta = min(beta, v)
    return v


# Driver Code
result = alpha_beta_search('S')
print("Optimal Value =", result)

Value = 3
# Alpha-Beta Pruning for Intelligent Warehouse Robot
# Multi-Agent Environment

# Warehouse Grid
grid = [
    [1, 2, 3],
    [2, 1, 5],
    [1, 4, 1]
]

rows = len(grid)
cols = len(grid[0])

# Start Position
start = (0, 0)

# Goal Position
goal = (2, 2)

# Enemy Robot Position
enemy = (1, 2)

# Possible Moves
moves = [(1, 0), (0, 1)]  # Down, Right


# Utility Function
def utility(position):
    # Goal reached
    if position == goal:
        return 100

    # Enemy reached
    if position == enemy:
        return -50

    x, y = position

    # Lower cost gives higher utility
    return 10 - grid[x][y]


# TERMINAL TEST
def terminal_test(position, depth):
    if position == goal:
        return True

    if position == enemy:
        return True

    if depth == 0:
        return True

    return False


# MAX-VALUE(state, alpha, beta)
def max_value(position, depth, alpha, beta):
    # TERMINAL TEST
    if terminal_test(position, depth):
        return utility(position)

    v = float('-inf')

    x, y = position

    # for each successor
    for dx, dy in moves:

        nx = x + dx
        ny = y + dy

        if 0 <= nx < rows and 0 <= ny < cols:

            v = max(v,
                    min_value((nx, ny),
                              depth - 1,
                              alpha,
                              beta))

            # Beta Cutoff
            if v >= beta:
                print("Beta Pruning at:", (nx, ny))
                return v

            # Update Alpha
            alpha = max(alpha, v)

    return v


# MIN-VALUE(state, alpha, beta)
def min_value(position, depth, alpha, beta):
    # TERMINAL TEST
    if terminal_test(position, depth):
        return utility(position)

    v = float('inf')

    x, y = position

    # for each successor
    for dx, dy in moves:

        nx = x + dx
        ny = y + dy

        if 0 <= nx < rows and 0 <= ny < cols:

            v = min(v,
                    max_value((nx, ny),
                              depth - 1,
                              alpha,
                              beta))

            # Alpha Cutoff
            if v <= alpha:
                print("Alpha Pruning at:", (nx, ny))
                return v

            # Update Beta
            beta = min(beta, v)

    return v


# ALPHA-BETA-SEARCH(state)
def alpha_beta_search(start, depth):
    alpha = float('-inf')
    beta = float('inf')

    return max_value(start,
                     depth,
                     alpha,
                     beta)


# Search Depth
depth = 3

# Run Alpha-Beta Pruning
result = alpha_beta_search(start, depth)

print("\nOptimal Utility Value:", result)
