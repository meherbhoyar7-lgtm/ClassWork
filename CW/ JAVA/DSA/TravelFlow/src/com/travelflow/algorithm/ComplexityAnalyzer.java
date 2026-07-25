package com.travelflow.algorithm;

import com.travelflow.model.Route;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * Benchmarking utility for comparing algorithm performance.
 * All benchmark results are logged to benchmark.csv.
 *
 * DSA: Complexity & Algorithms (M1, M2 – CO1, CO2)
 */
public class ComplexityAnalyzer {

    // You can change this path to a fixed location for debugging
    private static final String CSV_FILE = "benchmark.csv";

    /**
     * Benchmarks linear search vs binary search for finding routes.
     */
    public static void benchmarkSearch(Route[] routes, int count) {
        if (count == 0) {
            System.out.println("  No routes to benchmark. Add some routes first.");
            return;
        }
        String source = routes[0].getSource();
        String destination = routes[0].getDestination();
        String routeCode = routes[count - 1].getRouteCode();

        System.out.println("\n  =========================================================");
        System.out.println("   SEARCH BENCHMARK  (dataset size: " + count + " routes)");
        System.out.println("  =========================================================");

        // Debug: show where the CSV will be saved
        File csvFile = new File(CSV_FILE);
        System.out.println("  [DEBUG] Benchmark CSV path: " + csvFile.getAbsolutePath());

        long start = System.nanoTime();
        for (int rep = 0; rep < 1000; rep++) {
            SearchAlgorithms.linearSearch(routes, count, source, destination);
        }
        long linearTimeMicros = (System.nanoTime() - start) / 1000;

        Route[] sorted = SortingAlgorithms.copyArray(routes);
        for (int i = 1; i < count; i++) {
            Route key = sorted[i];
            int j = i - 1;
            while (j >= 0 && sorted[j].getRouteCode().compareToIgnoreCase(key.getRouteCode()) > 0) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = key;
        }

        start = System.nanoTime();
        for (int rep = 0; rep < 1000; rep++) {
            SearchAlgorithms.binarySearchByRouteCode(sorted, count, routeCode);
        }
        long binaryTimeMicros = (System.nanoTime() - start) / 1000;

        System.out.println("  +-----------------------+-----------------+");
        System.out.println("  | Algorithm             | Time (µs/1000x) |");
        System.out.println("  +-----------------------+-----------------+");
        System.out.printf("  | Linear Search (O(n))  | %-15d |\n", linearTimeMicros);
        System.out.printf("  | Binary Search (O(lgn))| %-15d |\n", binaryTimeMicros);
        System.out.println("  +-----------------------+-----------------+");
        System.out.println("  * Times are total for 1000 repetitions.\n");

        // Log to CSV
        logToCsv("SEARCH", "LINEAR",  count, linearTimeMicros, 0, "1000 reps");
        logToCsv("SEARCH", "BINARY",  count, binaryTimeMicros, 0, "1000 reps");
    }

    /**
     * Benchmarks merge sort vs quick sort on the current route dataset.
     */
    public static void benchmarkSort(Route[] routes, int count) {
        if (count == 0) {
            System.out.println("  No routes to benchmark. Add some routes first.");
            return;
        }

        System.out.println("\n  =========================================================");
        System.out.println("   SORTING BENCHMARK  (dataset size: " + count + " routes)");
        System.out.println("  =========================================================");

        Route[] copy1 = SortingAlgorithms.copyArray(routes);
        long start1 = System.nanoTime();
        long mergeComparisons = SortingAlgorithms.mergeSortByPrice(copy1, 0, count - 1);
        long mergeTimeNanos = System.nanoTime() - start1;

        Route[] copy2 = SortingAlgorithms.copyArray(routes);
        long start2 = System.nanoTime();
        long quickComparisons = SortingAlgorithms.quickSortByPrice(copy2, 0, count - 1);
        long quickTimeNanos = System.nanoTime() - start2;

        System.out.println("  +-----------------------+-----------+-----------------+");
        System.out.println("  | Algorithm             | Compares  | Time (ns)       |");
        System.out.println("  +-----------------------+-----------+-----------------+");
        System.out.printf("  | Merge Sort O(n log n) | %-9d | %-15d |\n", mergeComparisons, mergeTimeNanos);
        System.out.printf("  | Quick Sort O(n log n) | %-9d | %-15d |\n", quickComparisons, quickTimeNanos);
        System.out.println("  +-----------------------+-----------+-----------------+\n");

        // Log to CSV
        logToCsv("SORT", "MERGE", count, mergeTimeNanos, mergeComparisons, "by price");
        logToCsv("SORT", "QUICK", count, quickTimeNanos, quickComparisons, "by price");
    }

    /**
     * Writes a single benchmark result line to CSV.
     * Header (written once): Operation,Algorithm,Size,TimeMicros,Comparisons,Notes
     */
    private static void logToCsv(String operation, String algorithm,
                                 int size, long timeMicros, long comparisons, String note) {
        boolean writeHeader = false;
        File file = new File(CSV_FILE);
        if (!file.exists()) {
            writeHeader = true;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(CSV_FILE, true))) {
            if (writeHeader) {
                bw.write("Operation,Algorithm,Size,TimeMicros,Comparisons,Notes");
                bw.newLine();
            }
            bw.write(String.format(
                    "%s,%s,%d,%d,%d,%s",
                    escapeCsv(operation),
                    escapeCsv(algorithm),
                    size,
                    timeMicros,
                    comparisons,
                    escapeCsv(note)
            ));
            bw.newLine();
            System.out.println("  [INFO] Logged benchmark to CSV file.");
        } catch (IOException e) {
            System.err.println("  [ERROR] Failed to write CSV: " + e.getMessage());
        }
    }

    /**
     * Simple CSV escape (no commas or newlines in values).
     * In practice you can use a library like Apache Commons CSV.
     */
    private static String escapeCsv(String s) {
        if (s == null) return "";
        return s.replace(",", ";").replace("\n", " ").replace("\r", " ");
    }
}
