import collections
from flask import Flask
app = Flask(__name__)
grid = [
[0,0,0],
[1,1,0],
[0,0,0]
]
print(grid)
start = (0,0)
goal = (2,2)
moves = [(0,0),(0,1),(0,2),(1,2),(2,2)]
@app.route('/')
def home():
   return "<h1>Robot Navigation using Grid</h1>"

if __name__ == '__main__':
   app.run(debug=True)
for step,(x,y) in enumerate(moves):
   print(f"\nStep {step+1}")
   for i in range(3):
       for j in range(3):
           if (i,j)==(x,y):
               print("R", end=" ")
           elif (i,j) in moves[:step]:
               print("*", end=" ")
           else:
               print(grid[i][j], end=" ")
       print()