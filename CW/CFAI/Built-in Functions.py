name = input("Enter your name: ")
print(f"Hi {name}! Let's explore Python built-ins!")

# 1. str() + input() + print()
user_text = str(input("Enter any text: "))
print(f"You typed: {user_text}")

# 2. int() + float() + math functions
age = int(input("Enter your age: "))
height = float(input("Enter height (m): "))
print(f"Age: {age}, Height: {height}")

# 3. abs(), sum(), min(), max(), round()
numbers = [10, -5, 3, 8, -2]
print(f"Numbers: {numbers}")
print(f"Absolute of -5: {abs(-5)}")
print(f"Sum: {sum(numbers)}")
print(f"Min: {min(numbers)}, Max: {max(numbers)}")
print(f"Rounded {height}: {round(height, 1)}")

# 4. bool()
is_student = bool(input("Are you student? (y/n): ").lower() == 'y')
print(f"Student status: {is_student}")

# 5. list(), tuple(), dict()
user_list = list(input("Enter 3 numbers (space separated): ").split())
user_tuple = tuple(user_list)
user_dict = dict(zip(['a','b','c'], user_list))
print(f"List: {user_list}")
print(f"Tuple: {user_tuple}")
print(f"Dict: {user_dict}")

# 6. len(), range()
print(f"List length: {len(user_list)}")
for i in range(3):
    print(f"Index {i}: {user_list[i]}")

# 7. enumerate()
print("\nWith enumerate():")
for index, value in enumerate(user_list):
    print(f"{index}: {value}")

# 8. zip() + sorted()
fruits = ['banana', 'apple', 'cherry']
scores = [85, 92, 78]
paired = list(zip(fruits, scores))
print(f"Zipped: {paired}")
print(f"Sorted by score: {sorted(paired, key=lambda x: x[1], reverse=True)}")

# 9. REVERSE PRINT (slicing)
print("\nBACKWARDS:")
for char in user_text[::-1]:
    print(char, end=" ")
print()

# 10. FINAL INTERACTION
choice = input("\nContinue? (y/n): ")
print(f"Thanks {name}!")