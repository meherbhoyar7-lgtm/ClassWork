package pharmatrack.optimization;

import pharmatrack.models.DeliveryTask;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DeliveryScheduler {

    // Activity Selection Problem (Greedy)
    public static List<DeliveryTask> scheduleDeliveries(List<DeliveryTask> tasks) {
        if (tasks == null || tasks.isEmpty()) return new ArrayList<>();

        // Sort tasks by end time
        Collections.sort(tasks, Comparator.comparingInt(DeliveryTask::getEndTime));

        List<DeliveryTask> selectedTasks = new ArrayList<>();
        
        // The first task is always selected
        DeliveryTask lastSelected = tasks.get(0);
        selectedTasks.add(lastSelected);

        for (int i = 1; i < tasks.size(); i++) {
            DeliveryTask currentTask = tasks.get(i);
            // If this task starts after or when the last selected task finishes
            if (currentTask.getStartTime() >= lastSelected.getEndTime()) {
                selectedTasks.add(currentTask);
                lastSelected = currentTask;
            }
        }

        return selectedTasks;
    }
}
