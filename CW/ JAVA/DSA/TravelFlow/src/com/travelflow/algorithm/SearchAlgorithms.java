package com.travelflow.algorithm;

import com.travelflow.model.Route;

/**
 * Search algorithm implementations for Route arrays.
 *
 * DSA: Complexity & Algorithms (M1, M2 – CO1, CO2)
 */
public class SearchAlgorithms {

    /**
     * Linear search for routes matching source and destination.
     * Works on unsorted arrays. O(n)
     *
     * @return array of matching routes (may be empty)
     */
    public static Route[] linearSearch(Route[] routes, int count, String source, String destination) {
        Route[] results = new Route[count];
        int found = 0;
        for (int i = 0; i < count; i++) {
            if (routes[i].getSource().equalsIgnoreCase(source)
                    && routes[i].getDestination().equalsIgnoreCase(destination)) {
                results[found++] = routes[i];
            }
        }
        Route[] trimmed = new Route[found];
        System.arraycopy(results, 0, trimmed, 0, found);
        return trimmed;
    }

    /**
     * Binary search for a route by routeCode on a sorted (by routeCode) array.
     * Array must be sorted by routeCode before calling. O(log n)
     *
     * @return the matching Route, or null
     */
    public static Route binarySearchByRouteCode(Route[] routes, int count, String routeCode) {
        int low = 0, high = count - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int cmp = routes[mid].getRouteCode().compareToIgnoreCase(routeCode);
            if (cmp == 0) return routes[mid];
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }

    /**
     * Binary search for routes by price on a price-sorted array.
     * Returns the first route with price >= targetPrice. O(log n)
     */
    public static int binarySearchByPrice(Route[] routes, int count, double targetPrice) {
        int low = 0, high = count - 1, result = count;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (routes[mid].getPrice() >= targetPrice) {
                result = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return result;
    }
}
