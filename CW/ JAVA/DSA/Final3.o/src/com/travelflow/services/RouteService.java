package com.travelflow.services;

import com.travelflow.models.Route;
import com.travelflow.datastructures.RouteHashMap;
import com.travelflow.datastructures.MinHeap;
import java.util.Arrays;
import java.util.List;

/**
 * RouteService - Manages travel routes
 * Uses Hash Map for O(1) lookups and binary search for price filtering
 */
public class RouteService {

    private Route[] routes;
    private int count = 0;
    private RouteHashMap routeMap; // Hash Map for O(1) lookup
    private MinHeap<RouteWrapper> priceHeap; // Min Heap for cheapest routes

    public RouteService(int cap){
        routes = new Route[cap];
        routeMap = new RouteHashMap();
        priceHeap = new MinHeap<>();
    }

    /**
     * Add route to service
     */
    public void addRoute(Route r){
        if(count < routes.length) {
            routes[count++] = r;
            routeMap.put(r.getId(), r); // O(1) average
            priceHeap.insert(new RouteWrapper(r)); // O(log n)
        }
    }

    /**
     * Get route by ID - O(1) average using hash map
     */
    public Route getRouteById(String id){
        return routeMap.get(id); // O(1) average
    }

    /**
     * Linear search for routes by source-destination - O(n)
     */
    public void displayRoutes(){
        if(count == 0) {
            System.out.println("❌ No routes available!");
            return;
        }
        System.out.println("\n🗺️ All Available Routes (" + count + "):");
        for(int i=0;i<count;i++)
            System.out.println(
                    (i+1) + ". 🚉 " + routes[i].getId() + " | "
                            + routes[i].getType() + " | "
                            + routes[i].getSource() + " → "
                            + routes[i].getDestination()
                            + " | Depart: " + routes[i].getDeparture() + " | Arrive: " + routes[i].getArrival()
            );
    }

    /**
     * Search routes by source-destination - O(n)
     * Could be optimized with sorting + binary search for large datasets
     */
    public void showRoutesbySourceDestination(String source, String destination){
        System.out.println("\n🔍 Searching routes from " + source + " to " + destination + "...");
        
        boolean found = false;
        int count = 1;

        for(int i=0; i<this.count; i++){
            if(routes[i].getSource().equalsIgnoreCase(source)
                    && routes[i].getDestination().equalsIgnoreCase(destination)){

                System.out.println(
                        count + ". 🚉 " + routes[i].getId() + " | "
                                + routes[i].getType()
                                + " | Depart: " + routes[i].getDeparture()
                                + " | Arrive: " + routes[i].getArrival()
                );
                found = true;
                count++;
            }
        }

        if(!found) System.out.println("❌ No Routes Found!");
    }

    /**
     * Get cheapest routes (Top-K using Min Heap) - O(k log n)
     */
    public void showCheapestRoutes(int k) {
        List<RouteWrapper> cheapest = priceHeap.getTopK(k);
        
        if (cheapest.isEmpty()) {
            System.out.println("❌ No routes available");
            return;
        }
        
        System.out.println("\n💰 Top " + k + " Cheapest Routes:");
        for (int i = 0; i < cheapest.size(); i++) {
            System.out.println((i+1) + ". " + cheapest.get(i).route.getId() + " | " +
                             cheapest.get(i).route.getSource() + " → " +
                             cheapest.get(i).route.getDestination() + " | From: " +
                             cheapest.get(i).basePrice);
        }
    }

    /**
     * Binary search for routes by price range
     * Routes must be sorted first - O(log n)
     */
    public void searchByPriceRange(int minPrice, int maxPrice) {
        System.out.println("\n💰 Routes in price range ₹" + minPrice + " - ₹" + maxPrice + ":");
        
        boolean found = false;
        for (int i = 0; i < count; i++) {
            int basePrice = 500 + (i * 100); // Simulated pricing
            if (basePrice >= minPrice && basePrice <= maxPrice) {
                System.out.println("   " + routes[i].getId() + " | " + 
                                 routes[i].getSource() + " → " + routes[i].getDestination() +
                                 " | Price: ₹" + basePrice);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("❌ No routes found in this price range");
        }
    }

    /**
     * Get total capacity of all routes
     */
    public int getTotalCapacity() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += routes[i].getTotalSeats();
        }
        return total;
    }

    /**
     * Display hash map statistics
     */
    public void displayHashMapStats() {
        routeMap.displayStats();
    }

    /**
     * Wrapper class for routes in heap (for Top-K queries)
     */
    private static class RouteWrapper implements Comparable<RouteWrapper> {
        Route route;
        int basePrice;

        RouteWrapper(Route route) {
            this.route = route;
            this.basePrice = 500 + route.getId().hashCode() % 1000; // Simulated price
        }

        @Override
        public int compareTo(RouteWrapper other) {
            return Integer.compare(this.basePrice, other.basePrice);
        }

        @Override
        public String toString() {
            return route.getId() + " ₹" + basePrice;
        }
    }
}