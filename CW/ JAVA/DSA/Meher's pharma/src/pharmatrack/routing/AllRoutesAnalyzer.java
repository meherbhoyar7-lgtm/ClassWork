package pharmatrack.routing;

import java.util.*;

public class AllRoutesAnalyzer {
    private static final int INF = 99999;
    private int V;
    private int[][] dist;
    private Map<String, Integer> nodeToIndex;
    private Map<Integer, String> indexToNode;
    private int currentIndex = 0;

    public AllRoutesAnalyzer(int vertices) {
        this.V = vertices;
        dist = new int[V][V];
        nodeToIndex = new HashMap<>();
        indexToNode = new HashMap<>();

        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                if (i == j) dist[i][j] = 0;
                else dist[i][j] = INF;
            }
        }
    }

    private int getIndex(String node) {
        if (!nodeToIndex.containsKey(node)) {
            nodeToIndex.put(node, currentIndex);
            indexToNode.put(currentIndex, node);
            currentIndex++;
        }
        return nodeToIndex.get(node);
    }

    public void addRoute(String source, String destination, int cost) {
        int u = getIndex(source);
        int v = getIndex(destination);
        dist[u][v] = cost;
    }

    // Floyd-Warshall Algorithm
    public void analyzeAllRoutes() {
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
    }

    public void printCostMatrix() {
        System.out.println("All-Pairs Shortest Distribution Costs:");
        System.out.print(String.format("%10s", ""));
        for (int i = 0; i < V; i++) {
            if(indexToNode.containsKey(i))
                System.out.print(String.format("%10s", indexToNode.get(i)));
        }
        System.out.println();
        
        for (int i = 0; i < V; i++) {
            if(!indexToNode.containsKey(i)) continue;
            System.out.print(String.format("%10s", indexToNode.get(i)));
            for (int j = 0; j < V; j++) {
                if (dist[i][j] == INF)
                    System.out.print(String.format("%10s", "INF"));
                else
                    System.out.print(String.format("%10d", dist[i][j]));
            }
            System.out.println();
        }
    }
}
