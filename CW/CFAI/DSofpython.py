# list
numbers = [10, 20, 30, 40]
print(numbers)

# Print the position in list
numbers = [10, 20, 30, 40]
print(numbers[0])   # first element
print(numbers[2])   # third element

#ADD ELEMENTS to list
numbers = [10, 20]
numbers.append(30)
print(numbers)

#REMOVE ELEMENTS
numbers = [10, 20, 30]
numbers.remove(20)
print(numbers)

#FIND SUM OF LIST
numbers = [10, 20, 30]
print("Sum:", sum(numbers))

#concatination of list
list1 = [1, 2, 3]
list2 = [4, 5]

print("Concatenation:", list1 + list2)

#LOOP THROUGH LIST
numbers = [10, 20, 30]
for i in numbers:
    print(i)

#LIST OF DIFFERENT DATA TYPES
data = [10, "Hello", 3.5]
print(data)



#Lists (for Grid Environment)
grid = [
    ['S', '0', '0'],
    ['X', '0', '0'],
    ['0', '0', 'G']
]
print(grid[0][0])

#Shopping Cart : Store items and add a new item
cart = ["apple", "milk", "bread"]
cart.append("eggs")   # add item
print("Cart Items:", cart)

#Even Numbers Finder: Find even numbers from a list
numbers = [1, 2, 3, 4, 5, 6]
for n in numbers:
    if n % 2 == 0:
        print(n)

#Attendance Check: Check if a student is present
students = ["Ram" , "Sita", "Arjun"]
name = "Sita"
if name in students:
    print("Present")
else:
    print("Absent")

#Simple Sorting: Sort numbers
nums = [5, 2, 8, 1]
nums.sort()
print(nums)

#Robot Path Tracking: Store robot movement directions in a list
path = ["Right", "Up", "Up", "Left"]
for move in path:
    print("Robot moves:", move)


#Tuple
f = (10, 20, 30)
print("Value:", f)
print("Type:", type(f))

#set
g = {1, 2, 3}
print("Value:", g)
print("Type:", type(g))

#Student Record: Store student details (name, age, marks)
student = ("Ravi", 20, 85)
print("Name:", student[0])
print("Age:", student[1])
print("Marks:", student[2])

#Days of Week: Store constant data
days = ("Mon", "Tue", "Wed", "Thu", "Fri")
print(days)

# Robot Position: Store robot position as coordinates
position = (10, 20)
print("Robot Position:", position)

#dictionary
h = {"name": "Ram", "age": 20}
print("Value:", h)
print("Type:", type(h))

#Find marks of a student
marks = {
    "Ram": 80,
    "Sita": 90,
    "Arjun": 75
}
name = "Sita"
print("Marks:", marks[name])

#Shopping Cart with Prices: Store items with prices
cart = {
    "apple": 50,
    "milk": 30,
    "bread": 40
}
total = sum(cart. values())
print("Total Price:", total)


#Robot Direction Mapping :Store movement directions
moves = {
    "R": "Right",
    "L": "Left",
    "U": "Up",
    "D": "Down"
}
print(moves["R"])
print(moves["U"])

# Loops (While Loop)
# Used for robot movement.
goal = (3, 3)  # Define goal position first
x, y = 0, 0    # Starting position
while (x, y) != goal:
    print("Moving Robot")
    x += 1     # Update position to avoid infinite loop
    y += 1
print("Robot reached goal!")

# Countdown Timer: Print countdown using while loop
count = 5
while count > 0:
    print(count)
    count -= 1
print("Blast off!")

# Common Built-in Functions Examples
print("Built-in Functions Demo:")
print("len('AI') =", len("AI"))
print("type(10) =", type(10))
print("max(2,5,1) =", max(2,5,1))
print("min(2,5,1) =", min(2,5,1))
print("sum([1,2,3]) =", sum([1,2,3]))
print("abs(-10) =", abs(-10))

# User Defined Functions
# Simple Function
def greet():
    print("Hello")

greet()

# Function with Parameters
def add(a, b):
    print(a + b)

add(3, 4)

# Function with Return
def square(n):
    return n * n
print("square(5) =", square(5))

# Simple Robot Example
def move(x, y):
    print("Robot Position:", (x, y))

move(1, 2)  # Fixed: added missing closing parenthesis