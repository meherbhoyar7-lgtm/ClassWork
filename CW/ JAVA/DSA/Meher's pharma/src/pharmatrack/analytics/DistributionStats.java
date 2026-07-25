package pharmatrack.analytics;

public class DistributionStats {
    private int[] bit;
    private int n;

    // Fenwick Tree (Binary Indexed Tree) for cumulative distribution statistics
    public DistributionStats(int size) {
        this.n = size;
        this.bit = new int[n + 1];
    }

    public void recordDistribution(int index, int quantity) {
        index++; // 1-based indexing for BIT
        while (index <= n) {
            bit[index] += quantity;
            index += index & (-index);
        }
    }

    public int getCumulativeDistribution(int index) {
        int sum = 0;
        index++;
        while (index > 0) {
            sum += bit[index];
            index -= index & (-index);
        }
        return sum;
    }

    public int getDistributionInRange(int start, int end) {
        return getCumulativeDistribution(end) - getCumulativeDistribution(start - 1);
    }
}
