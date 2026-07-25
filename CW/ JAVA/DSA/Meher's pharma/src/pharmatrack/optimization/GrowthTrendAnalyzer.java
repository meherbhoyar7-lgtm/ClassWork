package pharmatrack.optimization;

import java.util.Arrays;

public class GrowthTrendAnalyzer {

    // Longest Increasing Subsequence (Dynamic Programming)
    // Analyzes an array of monthly demand figures to find longest increasing growth trend
    
    public static int analyzeDemandGrowth(int[] demands) {
        int n = demands.length;
        if (n == 0) return 0;

        int[] lis = new int[n];
        Arrays.fill(lis, 1);
        int max = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (demands[i] > demands[j] && lis[i] < lis[j] + 1) {
                    lis[i] = lis[j] + 1;
                }
            }
            if (lis[i] > max) {
                max = lis[i];
            }
        }

        return max;
    }
}
