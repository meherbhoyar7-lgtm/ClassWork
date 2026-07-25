package com.travelflow.util;

/**
 * Pretty-print utility for menus and tables.
 */
public class Display {

    public static void printMainMenu() {
        System.out.println("\n========================================");
        System.out.println("   TravelFlow - Travel Booking System   ");
        System.out.println("========================================");
        System.out.println(" 1. User Management");
        System.out.println(" 2. Route Management");
        System.out.println(" 3. Booking Management");
        System.out.println(" 4. Waitlist Management");
        System.out.println(" 5. Queue Processing");
        System.out.println(" 6. Refund Processing");
        System.out.println(" 7. Priority Services");
        System.out.println(" 8. Search & Algorithm Benchmarking");
        System.out.println(" 9. Cache Management");
        System.out.println("10. Admin Navigation");
        System.out.println(" 0. Exit");
        System.out.print(">>> Choose option: ");
    }

    public static void printUserMenu() {
        System.out.println("\n--- User Management ---");
        System.out.println("  1. Register User");
        System.out.println("  2. View User Profile");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printRouteMenu() {
        System.out.println("\n--- Route Management ---");
        System.out.println("  1. Add Route");
        System.out.println("  2. View All Routes");
        System.out.println("  3. Search Routes (by source-destination)");
        System.out.println("  4. Sort Routes by Price");
        System.out.println("  5. Sort Routes by Departure Time");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printBookingMenu() {
        System.out.println("\n--- Booking Management ---");
        System.out.println("  1. Book a Ticket");
        System.out.println("  2. Cancel a Booking");
        System.out.println("  3. View Booking History (by User)");
        System.out.println("  4. Undo Last Booking Action");
        System.out.println("  5. View Seat Map (by Route)");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printWaitlistMenu() {
        System.out.println("\n--- Waitlist Management ---");
        System.out.println("  1. Add to Waitlist");
        System.out.println("  2. View Waitlist (by Route)");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printQueueMenu() {
        System.out.println("\n--- Queue Processing ---");
        System.out.println("  1. View Booking Queue");
        System.out.println("  2. Process Next Booking");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printRefundMenu() {
        System.out.println("\n--- Refund Processing ---");
        System.out.println("  1. Request Refund");
        System.out.println("  2. Process Next Refund");
        System.out.println("  3. View Refund Queue");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printPriorityMenu() {
        System.out.println("\n--- Priority Services ---");
        System.out.println("  1. Submit Service Request");
        System.out.println("  2. Process Highest Priority Request");
        System.out.println("  3. Find Top-K Cheapest Routes");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printBenchmarkMenu() {
        System.out.println("\n--- Search & Algorithm Benchmarking ---");
        System.out.println("  1. Linear vs Binary Search Benchmark");
        System.out.println("  2. Sorting Benchmark (Merge vs Quick)");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printCacheMenu() {
        System.out.println("\n--- Cache Management ---");
        System.out.println("  1. Lookup Cached Route");
        System.out.println("  2. View Cache");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printNavMenu() {
        System.out.println("\n--- Admin Navigation ---");
        System.out.println("  1. Navigate to Page");
        System.out.println("  2. Go Back");
        System.out.println("  3. View Navigation History");
        System.out.println("  0. Back");
        System.out.print("  >>> ");
    }

    public static void printSeparator() {
        System.out.println("  ----------------------------------------");
    }
}