#Program 1
graph = {
    'A' : ['B','C'],
    'B' : ['D'],
    'C' : ['E'],
    'D' : [ ],
    'E' : [ ]
}

print("Graph :")
print(graph)


#Program 2
graph = {
    'A' : ['B','C'],
    'B' : ['D'],
    'C' : [],
    'D' : []
}

print()

#Program 3 : Display neighbour nodes
graph = {
    'A' : ['B','C'],
    'B' : ['D'],
    'C' : [],
}

node ='B'

print("Neighbours of", node, ":", graph[node])

#Program 4 : Add new location to the existing graph

graph = {
    'A':['B'],
    'B':['C'],
    'C':[]
}

graph['D'] = []

print("Updated graph :")
print(graph)

#Program 5 : Add connection between the nodes

graph = {
    'A':['B'],
    'B':['C'],
    'C':[],
    'D':[]
}

graph['C'].append('D')
print("Graph after adding edge:")
print(graph)

#Program 6 : Remove Location from graphb