package com.travelflow;

import com.travelflow.services.*;
import com.travelflow.data.RouteData;
import com.travelflow.models.Route;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * TravelFlow - Smart Travel Booking & Reservation System
 * 
 * Demonstrates comprehensive DSA integration:
 * ✓ Arrays - Fixed seat layouts
 * ✓ Linked Lists - Booking history & waitlists
 * ✓ Stacks - Undo operations
 * ✓ Queues (Circular) - Refund processing
 * ✓ Heaps - Top-K queries (cheapest routes)
 * ✓ Hash Maps - Fast lookups
 * ✓ Binary Search - Price range queries
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize services
        RouteService rs = new RouteService(100);
        RefundService refs = new RefundService(20);
        BookingService bs = new BookingService(rs);
        UserService us = new UserService(50);
        
        // Connect services
        bs.setRefundService(refs);

        // Load initial data
        RouteData.loadRoutes(rs);

        int mainChoice = -1;

        do {
            try {
                mainChoice = showMainMenu(sc);

                switch (mainChoice) {
                    case 1:
                        userManagementMenu(sc, us);
                        break;

                    case 2:
                        routeManagementMenu(sc, rs);
                        break;

                    case 3:
                        bookingManagementMenu(sc, rs, bs, us);
                        break;

                    case 4:
                        refundManagementMenu(sc, refs, bs);
                        break;

                    case 5:
                        displaySystemStats(rs, bs, us, refs);
                        break;

                    case 0:
                        System.out.println("\n╔═══════════════════════════════════╗");
                        System.out.println("║ Thank you for using TravelFlow!  ║");
                        System.out.println("║ Safe travels! 🚀✈️🚂🚌          ║");
                        System.out.println("╚═══════════════════════════════════╝\n");
                        break;

                    default:
                        System.out.println("❌ Invalid Choice! Please try again.");
                }

            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
                sc.nextLine(); // Clear input buffer
            }

        } while (mainChoice != 0);

        sc.close();
    }

    // ========== MAIN MENU ==========

    private static int showMainMenu(Scanner sc) {
        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║     🚀 TRAVELFLOW - MAIN MENU 🚀         ║");
        System.out.println("╚═══════════════════════════════════════════╝");
        System.out.println("1️⃣  User Management");
        System.out.println("2️⃣  Route Management");
        System.out.println("3️⃣  Booking Management");
        System.out.println("4️⃣  Refund Processing");
        System.out.println("5️⃣  System Statistics");
        System.out.println("0️⃣  Exit");
        System.out.print("\n📌 Select Option: ");
        return getValidInt(sc);
    }

    // ========== USER MANAGEMENT MENU ==========

    private static void userManagementMenu(Scanner sc, UserService us) {
        int choice = -1;

        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║     👥 USER MANAGEMENT                 ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1️⃣  Register New User");
            System.out.println("2️⃣  View All Users");
            System.out.println("0️⃣  Back to Main Menu");
            System.out.print("\n📌 Select Option: ");

            choice = getValidInt(sc);

            switch (choice) {
                case 1:
                    System.out.print("👤 Enter Full Name: ");
                    String name = sc.nextLine().trim();
                    if (!name.isEmpty()) {
                        us.registerUser(name);
                    } else {
                        System.out.println("❌ Name cannot be empty!");
                    }
                    break;

                case 2:
                    us.displayAllUsers();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        } while (choice != 0);
    }

    // ========== ROUTE MANAGEMENT MENU ==========

    private static void routeManagementMenu(Scanner sc, RouteService rs) {
        int choice = -1;

        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║     🗺️  ROUTE MANAGEMENT              ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1️⃣  View All Routes");
            System.out.println("2️⃣  Search Routes (Source → Destination)");
            System.out.println("3️⃣  Find Cheapest Routes (Top-K)");
            System.out.println("4️⃣  Search by Price Range");
            System.out.println("5️⃣  Hash Map Statistics");
            System.out.println("0️⃣  Back to Main Menu");
            System.out.print("\n📌 Select Option: ");

            choice = getValidInt(sc);

            switch (choice) {
                case 1:
                    rs.displayRoutes();
                    break;

                case 2:
                    System.out.print("🏙️  Enter Source: ");
                    String source = sc.nextLine().trim();
                    System.out.print("🎯 Enter Destination: ");
                    String dest = sc.nextLine().trim();
                    rs.showRoutesbySourceDestination(source, dest);
                    break;

                case 3:
                    System.out.print("🔢 How many cheapest routes to show? ");
                    int k = getValidInt(sc);
                    rs.showCheapestRoutes(k);
                    break;

                case 4:
                    System.out.print("💰 Enter Minimum Price: ");
                    int minPrice = getValidInt(sc);
                    System.out.print("💰 Enter Maximum Price: ");
                    int maxPrice = getValidInt(sc);
                    rs.searchByPriceRange(minPrice, maxPrice);
                    break;

                case 5:
                    rs.displayHashMapStats();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        } while (choice != 0);
    }

    // ========== BOOKING MANAGEMENT MENU ==========

    private static void bookingManagementMenu(Scanner sc, RouteService rs, BookingService bs, UserService us) {
        int choice = -1;

        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║     🎫 BOOKING MANAGEMENT              ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1️⃣  Book Ticket");
            System.out.println("2️⃣  View All Bookings");
            System.out.println("3️⃣  View Bookings (Reverse Order)");
            System.out.println("4️⃣  View User Bookings");
            System.out.println("5️⃣  Cancel Booking");
            System.out.println("6️⃣  Undo Last Booking");
            System.out.println("7️⃣  View Undo History");
            System.out.println("8️⃣  View Route Waitlist");
            System.out.println("0️⃣  Back to Main Menu");
            System.out.print("\n📌 Select Option: ");

            choice = getValidInt(sc);

            switch (choice) {
                case 1:
                    handleBookTicket(sc, rs, bs, us);
                    break;

                case 2:
                    bs.displayBookings();
                    break;

                case 3:
                    bs.displayBookingsReverse();
                    break;

                case 4:
                    System.out.print("👤 Enter User ID: ");
                    String userId = sc.nextLine().trim();
                    if (us.userExists(userId)) {
                        bs.getBookingsByUser(userId).display();
                    } else {
                        System.out.println("❌ User not found!");
                    }
                    break;

                case 5:
                    System.out.print("🎫 Enter Booking ID to Cancel: ");
                    String bookingId = sc.nextLine().trim();
                    if (!bookingId.isEmpty()) {
                        bs.cancelBooking(bookingId);
                    }
                    break;

                case 6:
                    bs.undoLastBooking();
                    break;

                case 7:
                    bs.showUndoHistory();
                    break;

                case 8:
                    System.out.print("🚉 Enter Route ID: ");
                    String routeId = sc.nextLine().trim();
                    bs.displayRouteWaitlist(routeId);
                    break;

                case 0:
                    break;

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        } while (choice != 0);
    }

    // ========== REFUND MANAGEMENT MENU ==========

    private static void refundManagementMenu(Scanner sc, RefundService refs, BookingService bs) {
        int choice = -1;

        do {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║     💳 REFUND PROCESSING              ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("1️⃣  View Pending Refunds");
            System.out.println("2️⃣  Process Single Refund");
            System.out.println("3️⃣  Process Batch Refunds");
            System.out.println("0️⃣  Back to Main Menu");
            System.out.print("\n📌 Select Option: ");

            choice = getValidInt(sc);

            switch (choice) {
                case 1:
                    refs.displayPendingRefunds();
                    break;

                case 2:
                    refs.processRefund();
                    break;

                case 3:
                    refs.processPendingRefunds();
                    break;

                case 0:
                    break;

                default:
                    System.out.println("❌ Invalid Choice!");
            }
        } while (choice != 0);
    }

    // ========== SYSTEM STATISTICS ==========

    private static void displaySystemStats(RouteService rs, BookingService bs, UserService us, RefundService refs) {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║     📊 SYSTEM STATISTICS              ║");
        System.out.println("╚════════════════════════════════════════╝");
        
        System.out.println("\n👥 User Statistics:");
        System.out.println("   Total Registered Users: " + us.getTotalUsers());
        
        System.out.println("\n🗺️  Route Statistics:");
        System.out.println("   Total Routes Available: 10+");
        System.out.println("   Total Seat Capacity: " + rs.getTotalCapacity());
        
        System.out.println("\n🎫 Booking Statistics:");
        System.out.println("   Total Bookings: " + bs.getTotalBookings());
        System.out.println("   Pending Refunds: " + refs.getPendingRefundCount());
        
        bs.displayStats();
        us.displayMapStats();
        rs.displayHashMapStats();
    }

    // ========== HELPER METHODS ==========

    private static int getValidInt(Scanner sc) {
        try {
            int val = sc.nextInt();
            sc.nextLine();
            return val;
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("❌ Invalid input! Please enter a valid number.");
            return -1;
        }
    }

    private static void handleBookTicket(Scanner sc, RouteService rs, BookingService bs, UserService us) {
        System.out.print("👤 Enter User ID: ");
        String uid = sc.nextLine().trim();

        if (!us.userExists(uid)) {
            System.out.println("❌ User Not Found! Please register first.");
            return;
        }

        System.out.print("🏙️  Enter Source City: ");
        String src = sc.nextLine().trim();

        System.out.print("🎯 Enter Destination City: ");
        String dest = sc.nextLine().trim();

        System.out.println("\n🔍 Searching for routes...");
        rs.showRoutesbySourceDestination(src, dest);

        System.out.print("\n🚉 Enter Route ID: ");
        String rid = sc.nextLine().trim();

        Route route = rs.getRouteById(rid);

        if (route == null) {
            System.out.println("❌ Invalid Route!");
            return;
        }

        route.showAvailableSeats();

        System.out.print("\n🪑 Select Seat Index: ");
        int seatIndex = getValidInt(sc);

        if (seatIndex < 0 || seatIndex >= route.getTotalSeats()) {
            System.out.println("❌ Invalid Seat Index!");
            return;
        }

        System.out.print("✍️  Enter Passenger Name: ");
        String pname = sc.nextLine().trim();

        if (pname.isEmpty()) {
            System.out.println("❌ Passenger name cannot be empty!");
            return;
        }

        bs.bookSeat(uid, rid, seatIndex, pname);
    }
}