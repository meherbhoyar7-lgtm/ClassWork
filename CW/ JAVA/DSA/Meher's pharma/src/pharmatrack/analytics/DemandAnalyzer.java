package pharmatrack.analytics;

public class DemandAnalyzer {
    private int[] tree;
    private int n;

    // Segment Tree for analyzing demand across specific time periods (e.g., days)
    public DemandAnalyzer(int[] arr) {
        n = arr.length;
        tree = new int[2 * n];
        build(arr);
    }

    private void build(int[] arr) {
        // Insert leaf nodes in tree
        for (int i = 0; i < n; i++)
            tree[n + i] = arr[i];

        // Build the tree by calculating parents
        for (int i = n - 1; i > 0; --i)
            tree[i] = tree[i * 2] + tree[i * 2 + 1];
    }

    public void updateDemand(int dayIndex, int newDemand) {
        tree[dayIndex + n] = newDemand;
        dayIndex = dayIndex + n;
        for (int i = dayIndex; i > 1; i >>= 1)
            tree[i >> 1] = tree[i] + tree[i ^ 1];
    }

    public int queryTotalDemand(int startDay, int endDay) {
        int res = 0;
        for (startDay += n, endDay += n; startDay < endDay; startDay >>= 1, endDay >>= 1) {
            if ((startDay & 1) > 0) res += tree[startDay++];
            if ((endDay & 1) > 0) res += tree[--endDay];
        }
        return res;
    }
}
