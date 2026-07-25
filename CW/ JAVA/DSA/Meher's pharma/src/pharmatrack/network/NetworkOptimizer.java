package pharmatrack.network;

import java.util.*;

public class NetworkOptimizer {

    class Edge implements Comparable<Edge> {
        String source, destination;
        int cost;

        public Edge(String source, String destination, int cost) {
            this.source = source;
            this.destination = destination;
            this.cost = cost;
        }

        @Override
        public int compareTo(Edge other) {
            return this.cost - other.cost;
        }
    }

    private List<Edge> edges;
    private Set<String> facilities;

    public NetworkOptimizer() {
        edges = new ArrayList<>();
        facilities = new HashSet<>();
    }

    public void addRoute(String source, String destination, int cost) {
        edges.add(new Edge(source, destination, cost));
        facilities.add(source);
        facilities.add(destination);
    }

    // Kruskal's Algorithm to find MST
    public int calculateMinimumDistributionCost() {
        Collections.sort(edges);
        Map<String, String> parent = new HashMap<>();
        for (String f : facilities) {
            parent.put(f, f);
        }

        int mstCost = 0;
        int edgesIncluded = 0;

        for (Edge edge : edges) {
            String root1 = find(parent, edge.source);
            String root2 = find(parent, edge.destination);

            if (!root1.equals(root2)) {
                mstCost += edge.cost;
                union(parent, root1, root2);
                edgesIncluded++;
                System.out.println("Included route: " + edge.source + " -> " + edge.destination + " Cost: " + edge.cost);
            }

            if (edgesIncluded == facilities.size() - 1) {
                break;
            }
        }
        return mstCost;
    }

    private String find(Map<String, String> parent, String node) {
        if (parent.get(node).equals(node)) {
            return node;
        }
        return find(parent, parent.get(node));
    }

    private void union(Map<String, String> parent, String node1, String node2) {
        String root1 = find(parent, node1);
        String root2 = find(parent, node2);
        parent.put(root1, root2);
    }
}
