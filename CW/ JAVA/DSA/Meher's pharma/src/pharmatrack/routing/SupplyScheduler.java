package pharmatrack.routing;

import java.util.*;

public class SupplyScheduler {
    private Map<String, List<String>> adjList;
    private Map<String, Integer> inDegree;

    public SupplyScheduler() {
        adjList = new HashMap<>();
        inDegree = new HashMap<>();
    }

    public void addOperation(String operation) {
        adjList.putIfAbsent(operation, new ArrayList<>());
        inDegree.putIfAbsent(operation, 0);
    }

    public void addDependency(String preRequisite, String dependent) {
        addOperation(preRequisite);
        addOperation(dependent);
        adjList.get(preRequisite).add(dependent);
        inDegree.put(dependent, inDegree.get(dependent) + 1);
    }

    // Topological sorting
    public List<String> getSupplySchedule() {
        List<String> schedule = new ArrayList<>();
        Queue<String> queue = new LinkedList<>();

        for (Map.Entry<String, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.add(entry.getKey());
            }
        }

        while (!queue.isEmpty()) {
            String u = queue.poll();
            schedule.add(u);

            for (String neighbor : adjList.get(u)) {
                inDegree.put(neighbor, inDegree.get(neighbor) - 1);
                if (inDegree.get(neighbor) == 0) {
                    queue.add(neighbor);
                }
            }
        }

        if (schedule.size() != inDegree.size()) {
            System.out.println("Cycle detected in supply schedule! Operations cannot be scheduled.");
            return new ArrayList<>();
        }

        return schedule;
    }
}
