from traceback import print_tb

numbers = [10,20,30,40]
print(numbers)

#Print the position in list
numbers = [10,20,30,40]
print(numbers[0]) #first element
print(numbers[2]) #third element

#ADD ELEMENTS to list
numbers = [10,20]
numbers.append(30)
print(numbers)

#REMOVE ELEMENTS
numbers = [10,20,30,40]
numbers.remove(20)
print(numbers)

#Robot path list
path = []

#Add positions
path.append([0,0,])
path.append([0,1])
print("Robot Path : ", path)

moves =["Right" , "Left"]

#Insert moves at index 1
moves.insert(1, "Down")
print(moves)

moves = ["Right"]

#Add multiple moves
moves.extend(["Down" , "Left"])
print(moves)

#Robot moves list
moves = ["Right" , "Down" , "Left"]

#Remove move
moves.remove("Down")
print("Moves:" , moves)

moves = ["Right" , "Down" , "Left"]

del moves[0]
print(moves)

moves = ["Right" , "Down" ]
moves.clear()
print(moves)

moves = ["Right" , "Down" ,"Left"]

#Remove second move
moves.pop(1)
print(moves)

#List of robot moves
moves = ["Right" , "Down" ,"Left"]

#Loop through moves
for move in moves:
    print("Robot moves:" ,move)

#Robot path positions
path = [[0,0], [0,1], [1,1]]

#Loop through positions
for position in path:
    print("Robot at:" ,position)

#Robot steps taken
steps = [3,1,2]

#Sort steps
steps.sort()
print("Sorted Steps:" , steps)

steps = [3,1,2]

new_steps = sorted(steps)

print("Original:", steps)
print("Sorted Steps:", new_steps)

#Robot path
path = [
    [0,0],
    [0,1],
    [1,1],
]

print("Path:", path)

grid = [
    [0,0],
    [0,0]
]

#Place robot at position (0,1)
grid[0][1] = 1

print(grid)

#List of tuple positions
path = [(0,0), (0,1) , (1, 1) ]
for position in path:
    print("Robot at:" ,position)

positions = [(2,3)]

#Access elements
row = position[0]
column = position[1]

print("Row:" ,row)
print("Column:" ,column)