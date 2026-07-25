package pharmatrack.reports;

import pharmatrack.models.Medicine;
import java.util.List;

public class DemandRanker {
    
    // Quick Sort to rank medicines by demand frequency (descending)
    public static void rankByDemand(List<Medicine> arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            rankByDemand(arr, low, pi - 1);
            rankByDemand(arr, pi + 1, high);
        }
    }
    
    private static int partition(List<Medicine> arr, int low, int high) {
        int pivot = arr.get(high).getDemandFrequency();
        int i = (low - 1);
        
        for (int j = low; j < high; j++) {
            // Descending order
            if (arr.get(j).getDemandFrequency() >= pivot) {
                i++;
                // Swap
                Medicine temp = arr.get(i);
                arr.set(i, arr.get(j));
                arr.set(j, temp);
            }
        }
        // Swap pivot
        Medicine temp = arr.get(i + 1);
        arr.set(i + 1, arr.get(high));
        arr.set(high, temp);
        
        return i + 1;
    }
}
