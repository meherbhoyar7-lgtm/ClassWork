package com.travelflow.algorithm;

import com.travelflow.model.Route;

/**
 * Sorting algorithm implementations for Route arrays.
 *
 * DSA: Complexity & Algorithms (M1, M2 – CO1, CO2)
 */
public class SortingAlgorithms {

    /**
     * Merge sort on Route array by price (ascending).
     * @return number of comparisons made
     */
    public static long mergeSortByPrice(Route[] routes, int left, int right) {
        long comparisons = 0;
        if (left < right) {
            int mid = left + (right - left) / 2;
            comparisons += mergeSortByPrice(routes, left, mid);
            comparisons += mergeSortByPrice(routes, mid + 1, right);
            comparisons += mergeByPrice(routes, left, mid, right);
        }
        return comparisons;
    }

    private static long mergeByPrice(Route[] routes, int left, int mid, int right) {
        long comparisons = 0;
        int n1 = mid - left + 1;
        int n2 = right - mid;
        Route[] leftArr = new Route[n1];
        Route[] rightArr = new Route[n2];
        System.arraycopy(routes, left, leftArr, 0, n1);
        System.arraycopy(routes, mid + 1, rightArr, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            comparisons++;
            if (leftArr[i].getPrice() <= rightArr[j].getPrice()) {
                routes[k++] = leftArr[i++];
            } else {
                routes[k++] = rightArr[j++];
            }
        }
        while (i < n1) routes[k++] = leftArr[i++];
        while (j < n2) routes[k++] = rightArr[j++];
        return comparisons;
    }

    /**
     * Quick sort on Route array by price (ascending).
     * @return number of comparisons made
     */
    public static long quickSortByPrice(Route[] routes, int low, int high) {
        long comparisons = 0;
        if (low < high) {
            long[] result = partitionByPrice(routes, low, high);
            int pivotIdx = (int) result[0];
            comparisons += result[1];
            comparisons += quickSortByPrice(routes, low, pivotIdx - 1);
            comparisons += quickSortByPrice(routes, pivotIdx + 1, high);
        }
        return comparisons;
    }

    private static long[] partitionByPrice(Route[] routes, int low, int high) {
        long comparisons = 0;
        double pivot = routes[high].getPrice();
        int i = low - 1;
        for (int j = low; j < high; j++) {
            comparisons++;
            if (routes[j].getPrice() <= pivot) {
                i++;
                Route tmp = routes[i];
                routes[i] = routes[j];
                routes[j] = tmp;
            }
        }
        Route tmp = routes[i + 1];
        routes[i + 1] = routes[high];
        routes[high] = tmp;
        return new long[]{i + 1, comparisons};
    }

    /**
     * Merge sort on Route array by departure time (ascending, string comparison).
     * @return number of comparisons made
     */
    public static long mergeSortByDeparture(Route[] routes, int left, int right) {
        long comparisons = 0;
        if (left < right) {
            int mid = left + (right - left) / 2;
            comparisons += mergeSortByDeparture(routes, left, mid);
            comparisons += mergeSortByDeparture(routes, mid + 1, right);
            comparisons += mergeByDeparture(routes, left, mid, right);
        }
        return comparisons;
    }

    private static long mergeByDeparture(Route[] routes, int left, int mid, int right) {
        long comparisons = 0;
        int n1 = mid - left + 1;
        int n2 = right - mid;
        Route[] leftArr = new Route[n1];
        Route[] rightArr = new Route[n2];
        System.arraycopy(routes, left, leftArr, 0, n1);
        System.arraycopy(routes, mid + 1, rightArr, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            comparisons++;
            if (leftArr[i].getDepartureTime().compareTo(rightArr[j].getDepartureTime()) <= 0) {
                routes[k++] = leftArr[i++];
            } else {
                routes[k++] = rightArr[j++];
            }
        }
        while (i < n1) routes[k++] = leftArr[i++];
        while (j < n2) routes[k++] = rightArr[j++];
        return comparisons;
    }

    /**
     * Utility: Copy a Route array (for benchmarking without mutating original).
     */
    public static Route[] copyArray(Route[] original) {
        if (original == null) return null;
        Route[] copy = new Route[original.length];
        System.arraycopy(original, 0, copy, 0, original.length);
        return copy;
    }
}
