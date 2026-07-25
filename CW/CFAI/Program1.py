name =  input("Enter your name : ")
print("Hello", name)

a = 10
b = 5
print("Addition:", a + b)
print("Subtraction:", a - b)
print("Multiplication:", a * b)
print("Division:", a / b)

num =  int(input("Enter a number : "))
if num % 2 == 0:
    print("Even Number")
else:
    print("Odd Number")

# Sum of first 10 numbers
total = 0  # Avoid shadowing built-in sum()
for i in range(1, 11):
    total += i
    print("Sum:", total)

if 5 > 2:
    print("Five is greater than two!")
    print("5 > 2")

    x = y = z = "Orange"
    print(x)
    print(y)
    print(z)

    print("Hello World")
    print("Hello World")
    print("Hello World")

x = "awesome"
def myfun():
    print("Python is " + x)
myfun()

x = "awesome"
def myfun():
    x = "fantastic"
    print("Python is " + x)
myfun()
print("Python is " + x)

a =  int(input("Enter A value : "))
if 0 < a < 10:  # Cleaner chained comparison
    print("A is a single digit number")
else:
    print("A is not a single digit number")

thislist = ["apple", "banana", "cherry"]
print(thislist)

thislist = ["apple", "banana", "cherry"]
print(thislist[1])

thislist = ["apple", "banana", "cherry"]
thislist[1] = "blackcurrant"
print(thislist)

thislist = ["apple", "banana", "cherry"]
print(len(thislist))

thislist.append("orange")
print("After append : " , thislist)

thislist.clear()
print("After clear():", thislist)


thistuple = ["apple", "banana", "cherry"]
print(thistuple)

thistuple = ["apple", "banana", "cherry"]
print(thistuple[1])

thistuple = ("apple", "banana", "cherry" , "orange" , "mango" , "pineapple")
print(thistuple[2:5])

tuple1 = ("a" , "b" , "c")
tuple2 =(1,2,3)

tuple3 = tuple1 + tuple2
print(tuple3)

thistuple = (("apple", "banana", "cherry"))
print(thistuple)


thisset = {"apple", "banana", "cherry"}
print(thisset)

thisset = {"apple", "banana", "cherry"}

for x in thisset:
    print(x)

thisset = {"apple", "banana", "cherry"}
print("banana" in thisset)

thisset = {"apple", "banana", "cherry"}
thisset.add("orange")
print(thisset)

thisset = {"apple", "banana", "cherry"}
thisset.update({"orange", "mango" , "graphes"})
print(thisset)

thisdict = {
    "brand": "Ford",
    "model": "Mustang",
    "year": 1964
}
print(thisdict)

x = thisdict["model"]
print(x)

for x in thisdict:
    print(x)

for x in thisdict:
    print(thisdict[x])

for x in thisdict.values():
    print(x)

for x,y in thisdict.items():
    print(x,y)