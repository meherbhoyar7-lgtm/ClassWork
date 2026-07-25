package com.travelflow.service;

import com.travelflow.datastructures.DoublyLinkedList;
import com.travelflow.datastructures.HashMap;
import com.travelflow.model.Route;

import java.util.Scanner;

/**
 * LRU Cache for frequently accessed routes.
 * Combines custom HashMap + DoublyLinkedList.
 *
 * DSA: Hashing & Collections (M6 – CO6)
 */
public class CacheService {

    /** Internal wrapper to pair routeCode with Route in the DLL. */
    private static class CacheEntry {
        String routeCode;
        Route route;
        CacheEntry(String routeCode, Route route) {
            this.routeCode = routeCode;
            this.route = route;
        }
        @Override
        public String toString() {
            return routeCode + " => " + route;
        }
    }

    private final int capacity;
    private int currentSize;
    private final HashMap<String, DoublyLinkedList.Node<CacheEntry>> cacheMap;
    private final DoublyLinkedList<CacheEntry> orderList; // head = most recent, tail = least recent
    private final RouteService routeService;

    public CacheService(int capacity, RouteService routeService) {
        this.capacity = capacity;
        this.currentSize = 0;
        this.cacheMap = new HashMap<>(capacity * 2);
        this.orderList = new DoublyLinkedList<>();
        this.routeService = routeService;
    }

    /**
     * Looks up a route by code. If in cache, returns from cache (and promotes).
     * If not in cache, fetches from RouteService and caches it.
     */
    public Route getRoute(String routeCode) {
        DoublyLinkedList.Node<CacheEntry> node = cacheMap.get(routeCode);
        if (node != null) {
            // Cache hit – move to front
            CacheEntry entry = node.data;
            orderList.removeNode(node);
            orderList.addFirst(entry);
            // Update map to new head node
            cacheMap.put(routeCode, orderList.getHead());
            System.out.println("  [CACHE HIT] " + routeCode);
            return entry.route;
        }

        // Cache miss – fetch from route com.travelflow.service
        Route route = routeService.getRoute(routeCode);
        if (route == null) {
            System.out.println("  [CACHE MISS] Route " + routeCode + " not found in system.");
            return null;
        }
        putRoute(routeCode, route);
        System.out.println("  [CACHE MISS] Loaded " + routeCode + " into cache.");
        return route;
    }

    /** Puts a route into the cache. Evicts LRU if at capacity. */
    public void putRoute(String routeCode, Route route) {
        // If already in cache, update
        DoublyLinkedList.Node<CacheEntry> existing = cacheMap.get(routeCode);
        if (existing != null) {
            orderList.removeNode(existing);
            currentSize--;
        }

        // Evict LRU if full
        if (currentSize >= capacity) {
            DoublyLinkedList.Node<CacheEntry> tailNode = orderList.getTail();
            if (tailNode != null) {
                cacheMap.remove(tailNode.data.routeCode);
                orderList.removeLast();
                currentSize--;
                System.out.println("  [CACHE EVICT] " + tailNode.data.routeCode);
            }
        }

        // Insert at front
        CacheEntry entry = new CacheEntry(routeCode, route);
        orderList.addFirst(entry);
        cacheMap.put(routeCode, orderList.getHead());
        currentSize++;
    }

    /** Interactive cache lookup from console. */
    public void lookupCachedRoute(Scanner sc) {
        System.out.print("  Enter Route Code: ");
        String code = sc.nextLine().trim().toUpperCase();
        Route route = getRoute(code);
        if (route != null) {
            System.out.println("  " + route);
        }
    }

    /** Displays the current cache contents (MRU → LRU). */
    public void displayCache() {
        System.out.println("  --- LRU Cache (capacity=" + capacity + ", size=" + currentSize + ") ---");
        System.out.println("  (Most Recently Used → Least Recently Used)");
        orderList.display();
    }
}