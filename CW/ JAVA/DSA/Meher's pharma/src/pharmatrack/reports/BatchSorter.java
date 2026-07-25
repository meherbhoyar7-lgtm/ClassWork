package pharmatrack.reports;

import pharmatrack.models.Medicine;
import java.util.Arrays;
import java.util.List;

public class BatchSorter {

    // Radix sort for sorting batch numbers (assuming numeric strings for simplicity)
    public static void sortBatches(List<Medicine> arr) {
        if (arr.isEmpty()) return;
        
        // Find maximum number to know number of digits
        int max = getMaxNumericBatch(arr);

        // Do counting sort for every digit.
        for (int exp = 1; max / exp > 0; exp *= 10)
            countSort(arr, exp);
    }

    private static int getMaxNumericBatch(List<Medicine> arr) {
        int mx = 0;
        for (Medicine m : arr) {
            try {
                int batchNum = Integer.parseInt(m.getBatchNumber());
                if (batchNum > mx) mx = batchNum;
            } catch (NumberFormatException e) {
                // Ignore non-numeric batch numbers for radix sort example
            }
        }
        return mx;
    }

    private static void countSort(List<Medicine> arr, int exp) {
        int n = arr.size();
        Medicine output[] = new Medicine[n]; 
        int i;
        int count[] = new int[10];
        Arrays.fill(count, 0);

        for (i = 0; i < n; i++) {
            int batchNum = 0;
            try {
                batchNum = Integer.parseInt(arr.get(i).getBatchNumber());
            } catch (NumberFormatException e) { }
            count[(batchNum / exp) % 10]++;
        }

        for (i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (i = n - 1; i >= 0; i--) {
            int batchNum = 0;
            try {
                batchNum = Integer.parseInt(arr.get(i).getBatchNumber());
            } catch (NumberFormatException e) { }
            output[count[(batchNum / exp) % 10] - 1] = arr.get(i);
            count[(batchNum / exp) % 10]--;
        }

        for (i = 0; i < n; i++)
            arr.set(i, output[i]);
    }
}
