package pharmatrack.optimization;

import pharmatrack.models.Medicine;
import java.util.List;

public class StorageSelector {

    // 0/1 Knapsack Problem (Dynamic Programming)
    // Select combination of medicines to store within strict storage limits
    // maximizing total utility/demand. (Assuming weight = 1 per stock for simplicity, or volume)
    
    public static int selectOptimalStorage(List<Medicine> items, int maxCapacity) {
        int n = items.size();
        int[][] dp = new int[n + 1][maxCapacity + 1];

        // Build table dp[][] in bottom up manner
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= maxCapacity; w++) {
                if (i == 0 || w == 0) {
                    dp[i][w] = 0;
                } else if (items.get(i - 1).getStockLevel() <= w) {
                    dp[i][w] = Math.max(
                        items.get(i - 1).getDemandFrequency() + dp[i - 1][w - items.get(i - 1).getStockLevel()],
                        dp[i - 1][w]
                    );
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }
        
        return dp[n][maxCapacity];
    }
}
