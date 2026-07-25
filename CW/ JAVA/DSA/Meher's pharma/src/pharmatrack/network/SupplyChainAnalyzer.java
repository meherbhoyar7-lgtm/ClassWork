package pharmatrack.network;

import java.util.*;

public class SupplyChainAnalyzer {
    private Map<String, List<String>> adjList;

    public SupplyChainAnalyzer() {
        adjList = new HashMap<>();
    }

    public void addFacility(String facilityId) {
        adjList.putIfAbsent(facilityId, new ArrayList<>());
    }

    public void addConnection(String from, String to) {
        addFacility(from);
        addFacility(to);
        adjList.get(from).add(to);
        adjList.get(to).add(from); // Undirected for basic connectivity
    }

    // BFS to find if all facilities are connected to the main warehouse
    public boolean isNetworkConnected(String startNode) {
        if (!adjList.containsKey(startNode)) return false;

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(startNode);
        queue.add(startNode);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            for (String neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        return visited.size() == adjList.size();
    }

    // DFS to detect loops/cycles in the supply chain (e.g. redundant routes)
    public boolean hasRedundantRoutes() {
        Set<String> visited = new HashSet<>();
        for (String node : adjList.keySet()) {
            if (!visited.contains(node)) {
                if (dfsDetectCycle(node, visited, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfsDetectCycle(String current, Set<String> visited, String parent) {
        visited.add(current);
        for (String neighbor : adjList.get(current)) {
            if (!visited.contains(neighbor)) {
                if (dfsDetectCycle(neighbor, visited, current)) {
                    return true;
                }
            } else if (!neighbor.equals(parent)) {
                return true;
            }
        }
        return false;
    }
}
