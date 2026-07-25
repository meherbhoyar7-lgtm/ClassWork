package pharmatrack.optimization;

import pharmatrack.models.Medicine;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ShipmentLoader {
    
    // We assume Medicine stockLevel acts as weight and demandFrequency acts as value for this context
    // Fractional Knapsack Problem (Greedy)
    public static double loadShipment(List<Medicine> items, int capacity) {
        
        // Sort items by value/weight ratio in descending order
        Collections.sort(items, (m1, m2) -> {
            double r1 = (double) m1.getDemandFrequency() / m1.getStockLevel();
            double r2 = (double) m2.getDemandFrequency() / m2.getStockLevel();
            return Double.compare(r2, r1);
        });

        double totalValue = 0.0;

        for (Medicine item : items) {
            if (capacity <= 0) break;

            if (item.getStockLevel() <= capacity) {
                totalValue += item.getDemandFrequency();
                capacity -= item.getStockLevel();
            } else {
                // Take fraction
                totalValue += item.getDemandFrequency() * ((double) capacity / item.getStockLevel());
                capacity = 0;
            }
        }

        return totalValue;
    }
}
