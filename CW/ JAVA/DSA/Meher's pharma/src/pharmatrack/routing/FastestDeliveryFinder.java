package pharmatrack.routing;

import java.util.*;

public class FastestDeliveryFinder {
    private Map<String, List<Edge>> adjList;

    class Edge {
        String target;
        int time;

        Edge(String target, int time) {
            this.target = target;
            this.time = time;
        }
    }

    public FastestDeliveryFinder() {
        adjList = new HashMap<>();
    }

    public void addRoute(String source, String destination, int time) {
        adjList.putIfAbsent(source, new ArrayList<>());
        adjList.putIfAbsent(destination, new ArrayList<>());
        adjList.get(source).add(new Edge(destination, time));
        // Assuming directed for delivery
    }

    // Dijkstra's algorithm
    public void findFastestRoutes(String source) {
        if (!adjList.containsKey(source)) {
            System.out.println("Source not found.");
            return;
        }

        Map<String, Integer> distances = new HashMap<>();
        for (String node : adjList.keySet()) {
            distances.put(node, Integer.MAX_VALUE);
        }
        distances.put(source, 0);

        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.time));
        pq.add(new Edge(source, 0));

        while (!pq.isEmpty()) {
            Edge current = pq.poll();
            String u = current.target;

            for (Edge neighbor : adjList.get(u)) {
                String v = neighbor.target;
                int weight = neighbor.time;

                if (distances.get(u) != Integer.MAX_VALUE && distances.get(u) + weight < distances.get(v)) {
                    distances.put(v, distances.get(u) + weight);
                    pq.add(new Edge(v, distances.get(v)));
                }
            }
        }

        System.out.println("Fastest delivery times from " + source + ":");
        for (Map.Entry<String, Integer> entry : distances.entrySet()) {
            System.out.println("To " + entry.getKey() + ": " + (entry.getValue() == Integer.MAX_VALUE ? "Unreachable" : entry.getValue() + " mins"));
        }
    }
}
