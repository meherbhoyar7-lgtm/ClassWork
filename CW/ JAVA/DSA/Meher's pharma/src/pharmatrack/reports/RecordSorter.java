package pharmatrack.reports;

import pharmatrack.models.Medicine;
import java.util.ArrayList;
import java.util.List;

public class RecordSorter {
    
    // Merge Sort for sorting medicine inventory records based on Medicine ID
    public static void sortRecords(List<Medicine> arr) {
        if (arr.size() < 2) return;
        
        int mid = arr.size() / 2;
        List<Medicine> left = new ArrayList<>(arr.subList(0, mid));
        List<Medicine> right = new ArrayList<>(arr.subList(mid, arr.size()));
        
        sortRecords(left);
        sortRecords(right);
        
        merge(arr, left, right);
    }
    
    private static void merge(List<Medicine> arr, List<Medicine> left, List<Medicine> right) {
        int i = 0, j = 0, k = 0;
        
        while (i < left.size() && j < right.size()) {
            if (left.get(i).getMedicineId().compareTo(right.get(j).getMedicineId()) <= 0) {
                arr.set(k++, left.get(i++));
            } else {
                arr.set(k++, right.get(j++));
            }
        }
        
        while (i < left.size()) {
            arr.set(k++, left.get(i++));
        }
        
        while (j < right.size()) {
            arr.set(k++, right.get(j++));
        }
    }
}
