package pharmatrack.routing;

import java.util.*;

public class CostEvaluator {
    class Edge {
        String source, destination;
        int cost;

        Edge(String source, String destination, int cost) {
            this.source = source;
            this.destination = destination;
            this.cost = cost;
        }
    }

    private List<Edge> edges;
    private Set<String> nodes;

    public CostEvaluator() {
        edges = new ArrayList<>();
        nodes = new HashSet<>();
    }

    public void addRoute(String source, String destination, int cost) {
        edges.add(new Edge(source, destination, cost));
        nodes.add(source);
        nodes.add(destination);
    }

    // Bellman-Ford algorithm
    public void evaluateCosts(String source) {
        Map<String, Integer> distances = new HashMap<>();
        for (String node : nodes) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(source, 0);

        int V = nodes.size();
        for (int i = 1; i < V; ++i) {
            for (Edge edge : edges) {
                String u = edge.source;
                String v = edge.destination;
                int weight = edge.cost;
                if (distances.get(u) != Integer.MAX_VALUE && distances.get(u) + weight < distances.get(v)) {
                    distances.put(v, distances.get(u) + weight);
                }
            }
        }

        // Check for negative-weight cycles
        for (Edge edge : edges) {
            String u = edge.source;
            String v = edge.destination;
            int weight = edge.cost;
            if (distances.get(u) != Integer.MAX_VALUE && distances.get(u) + weight < distances.get(v)) {
                System.out.println("Graph contains negative weight cycle. Evaluation invalid.");
                return;
            }
        }

        System.out.println("Optimal transportation costs from " + source + ":");
        for (Map.Entry<String, Integer> entry : distances.entrySet()) {
            System.out.println("To " + entry.getKey() + ": " + (entry.getValue() == Integer.MAX_VALUE ? "Unreachable" : entry.getValue() + " currency units"));
        }
    }
}
