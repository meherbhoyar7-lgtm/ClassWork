import java.io.*;
import java.util.*;

public class SalesReport {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("sales.txt"));

        HashMap<String, Double> regionSales = new HashMap<>();
        HashMap<String, Double> productSales = new HashMap<>();

        String line;
        while ((line = br.readLine()) != null) {
            String[] arr = line.split(",");
            String region = arr[0];
            String product = arr[1];
            double amount = Double.parseDouble(arr[2]);

            regionSales.put(region, regionSales.getOrDefault(region, 0.0) + amount);
            productSales.put(product, productSales.getOrDefault(product, 0.0) + amount);
        }
        br.close();

        // --- Region-wise Sales Summary ---
        System.out.println("=== Region-wise Sales ===");
        for (String r : regionSales.keySet())
            System.out.println(r + " : " + regionSales.get(r));

        // --- Find Top Performing Product ---
        String topProduct = "";
        double max = 0;

        for (String p : productSales.keySet()) {
            if (productSales.get(p) > max) {
                max = productSales.get(p);
                topProduct = p;
            }
        }

        System.out.println("\nTop Product = " + topProduct + " (Sales = " + max + ")");
    }
}
