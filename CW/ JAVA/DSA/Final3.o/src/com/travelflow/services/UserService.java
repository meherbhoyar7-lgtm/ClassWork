package com.travelflow.services;

import com.travelflow.models.User;
import java.util.HashMap;
import java.util.Map;

/**
 * UserService - Manages user registration and profile
 * Uses Hash Map for O(1) user lookup by ID
 */
public class UserService {

    private User[] users;
    private int count = 0;
    private int userCounter = 1;
    private Map<String, User> userMap; // Hash Map for O(1) lookup

    public UserService(int capacity) {
        users = new User[capacity];
        userMap = new HashMap<>();
    }

    /**
     * Register new user - O(1) average
     */
    public String registerUser(String name) {
        if (count >= users.length) {
            System.out.println("❌ User capacity exceeded!");
            return null;
        }

        String id = "U" + userCounter++;
        User user = new User(id, name);
        
        users[count++] = user;
        userMap.put(id, user); // O(1) average

        System.out.println("✅ User Registered Successfully!");
        System.out.println("📌 User ID: " + id + " | Name: " + name);

        return id;
    }

    /**
     * Check if user exists - O(1) using hash map
     */
    public boolean userExists(String userId) {
        return userMap.containsKey(userId); // O(1) average
    }

    /**
     * Get user by ID - O(1) using hash map
     */
    public User getUser(String userId) {
        return userMap.get(userId); // O(1) average
    }

    /**
     * Get user name - O(1)
     */
    public String getUserName(String userId) {
        User user = userMap.get(userId);
        return (user != null) ? user.getName() : null;
    }

    /**
     * Display all registered users - O(n)
     */
    public void displayAllUsers() {
        if (count == 0) {
            System.out.println("📭 No users registered yet!");
            return;
        }

        System.out.println("\n👥 Registered Users (" + count + "):");
        for (int i = 0; i < count; i++) {
            System.out.println((i+1) + ". " + users[i].getUserId() + " | " + users[i].getName());
        }
    }

    /**
     * Get total registered users
     */
    public int getTotalUsers() {
        return count;
    }

    /**
     * Display hash map statistics
     */
    public void displayMapStats() {
        System.out.println("\n📊 User Map Statistics:");
        System.out.println("   Total Users: " + userMap.size());
        System.out.println("   Capacity: " + count);
    }
}