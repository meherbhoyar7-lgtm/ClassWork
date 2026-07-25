#case study 1
graph={
    'A':['B','C'],
    'B':['D'],
    'C':['E'],
    'D':[],
    'E':[]
}
print(graph)

#case study 2
graph = {
    'A': ['B','C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
# Count the number of locations (nodes)
num_locations = len(graph.keys())
print("Number of locations:", num_locations)

#case study 3
graph = {
    'A': ['B','C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
print("Neighbours of A:",graph['A'])

#case study 4
graph = {
    'A': ['B','C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
graph['F']=[]
print(graph)

#case study 5
graph = {
    'A': ['B','C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
graph['C'].append('D')
print("Connection between C and d")
print(graph)

#case study 6
graph = {
    'A': ['B','C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
n=graph.pop('D')
print("D is removed")
print(graph)

#case study 7
graph = {
    'A': ['B', 'C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}

node = 'C'

if node in graph:
    print("Element exist and contain :", graph[node])
else:
    print("Element not found in graph")

#case study 8
graph = {
   'A': ['B', 'C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
count = 0
leaf_nodes = []
for node in graph:
    if len(graph[node]) == 0:   # if no outgoing edges → leaf
        count += 1
        leaf_nodes.append(node)
    else:
        # not a leaf, do nothing
        pass
print("Number of leaf nodes:", count)
print("Leaf nodes are:", leaf_nodes)

#case study 9
graph = {
   'A': ['B', 'C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
for node in graph:
    print("Node:", node, end=" -> Children: ")

    # check using if-else
    if len(graph[node]) > 0:
        for child in graph[node]:
            print(child, end=" ")
        print()
    else:
        print("No children")


#case study 10
graph = {
   'A': ['B', 'C'],
    'B': ['D'],
    'C': ['E'],
    'D': [],
    'E': []
}
start = 'A'
for child in graph[start]:
    print(start, "->", child, end="")
    if len(graph[child]) > 0:
        for next_node in graph[child]:
            print("->", next_node)
    else:
        print()