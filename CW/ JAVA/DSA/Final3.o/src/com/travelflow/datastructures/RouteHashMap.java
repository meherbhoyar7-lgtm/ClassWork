package com.travelflow.datastructures;

import com.travelflow.models.Route;
import java.util.ArrayList;
import java.util.List;

/**
 * Hash Map Implementation for Route Lookup
 * Maps routeId -> Route for O(1) average lookup time
 */
public class RouteHashMap {
    
    private static final int INITIAL_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;
    
    private Entry[] table;
    private int size;
    
    private static class Entry {
        String key;
        Route value;
        Entry next;
        
        Entry(String key, Route value) {
            this.key = key;
            this.value = value;
        }
    }
    
    public RouteHashMap() {
        this.table = new Entry[INITIAL_CAPACITY];
        this.size = 0;
    }
    
    /**
     * Hash function - O(1)
     */
    private int hash(String key) {
        return Math.abs(key.hashCode()) % table.length;
    }
    
    /**
     * Put route into map - O(1) average, O(n) worst case
     */
    public void put(String key, Route value) {
        if (size >= table.length * LOAD_FACTOR) {
            resize();
        }
        
        int index = hash(key);
        Entry entry = table[index];
        
        // Check if key already exists
        while (entry != null) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
            entry = entry.next;
        }
        
        // Add new entry at the beginning (O(1) insertion)
        Entry newEntry = new Entry(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
        size++;
    }
    
    /**
     * Get route from map - O(1) average, O(n) worst case
     */
    public Route get(String key) {
        int index = hash(key);
        Entry entry = table[index];
        
        while (entry != null) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
            entry = entry.next;
        }
        
        return null;
    }
    
    /**
     * Check if key exists - O(1) average
     */
    public boolean containsKey(String key) {
        return get(key) != null;
    }
    
    /**
     * Remove route from map - O(1) average
     */
    public Route remove(String key) {
        int index = hash(key);
        Entry entry = table[index];
        Entry prev = null;
        
        while (entry != null) {
            if (entry.key.equals(key)) {
                if (prev == null) {
                    table[index] = entry.next;
                } else {
                    prev.next = entry.next;
                }
                size--;
                return entry.value;
            }
            prev = entry;
            entry = entry.next;
        }
        
        return null;
    }
    
    /**
     * Get all routes - O(n)
     */
    public List<Route> getAllRoutes() {
        List<Route> routes = new ArrayList<>();
        for (Entry entry : table) {
            Entry current = entry;
            while (current != null) {
                routes.add(current.value);
                current = current.next;
            }
        }
        return routes;
    }
    
    /**
     * Get map size
     */
    public int size() {
        return size;
    }
    
    /**
     * Resize hash map when load factor exceeded
     */
    private void resize() {
        Entry[] oldTable = table;
        table = new Entry[oldTable.length * 2];
        size = 0;
        
        for (Entry entry : oldTable) {
            Entry current = entry;
            while (current != null) {
                put(current.key, current.value);
                current = current.next;
            }
        }
    }
    
    /**
     * Display statistics
     */
    public void displayStats() {
        System.out.println("\n📊 Hash Map Statistics:");
        System.out.println("   Size: " + size);
        System.out.println("   Capacity: " + table.length);
        System.out.println("   Load Factor: " + String.format("%.2f", (float)size / table.length));
        System.out.println("   Collision Ratio: " + getCollisionRatio());
    }
    
    /**
     * Calculate collision ratio
     */
    private double getCollisionRatio() {
        int collisions = 0;
        for (Entry entry : table) {
            if (entry != null) {
                Entry current = entry.next;
                while (current != null) {
                    collisions++;
                    current = current.next;
                }
            }
        }
        return (double) collisions / table.length;
    }
}
