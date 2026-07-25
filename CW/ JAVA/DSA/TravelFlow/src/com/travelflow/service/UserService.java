package com.travelflow.service;

import com.travelflow.datastructures.HashMap;
import com.travelflow.model.User;
import com.travelflow.util.IDGenerator;

import java.util.Scanner;

/**
 * Manages user registration and profile lookup.
 */
public class UserService {

    private final HashMap<String, User> userMap; // userId → User

    public UserService() {
        this.userMap = new HashMap<>(16);
    }

    /**
     * Registers a new user via console input.
     */
    public void registerUser(Scanner sc) {
        System.out.print("  Enter name: ");
        String name = sc.nextLine().trim();
        System.out.print("  Enter email: ");
        String email = sc.nextLine().trim();
        System.out.print("  Enter phone: ");
        String phone = sc.nextLine().trim();
        System.out.print("  Membership tier (STANDARD/SILVER/GOLD/PLATINUM): ");
        String tier = sc.nextLine().trim().toUpperCase();
        if (!tier.equals("STANDARD") && !tier.equals("SILVER")
                && !tier.equals("GOLD") && !tier.equals("PLATINUM")) {
            tier = "STANDARD";
        }
        String userId = IDGenerator.nextUserId();
        User user = new User(userId, name, email, phone, tier);
        userMap.put(userId, user);
        System.out.println("  [SUCCESS] User registered with ID: " + userId);
    }

    /**
     * Displays a user profile by userId.
     */
    public void viewProfile(Scanner sc) {
        System.out.print("  Enter User ID: ");
        String userId = sc.nextLine().trim();
        User user = userMap.get(userId);
        if (user == null) {
            System.out.println("  [ERROR] User not found.");
            return;
        }
        System.out.println("  +----------+--------------------+------------------------+--------------+------------+");
        System.out.println("  | UserID   | Name               | Email                  | Phone        | Tier       |");
        System.out.println("  +----------+--------------------+------------------------+--------------+------------+");
        System.out.println("  " + user);
        System.out.println("  +----------+--------------------+------------------------+--------------+------------+");
    }

    /** Lookup user by ID (used by other services). */
    public User getUser(String userId) {
        return userMap.get(userId);
    }
}