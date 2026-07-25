package com.travelflow;

import com.travelflow.algorithm.ComplexityAnalyzer;
import com.travelflow.datastructures.NavigationStack;
import com.travelflow.service.*;
import com.travelflow.util.Display;

import java.util.Scanner;

/**
 * TravelFlow – Smart Travel Booking & Reservation System
 *
 * Main entry point with interactive console menu.
 */
public class Main {

    // -------- Services --------
    private static UserService userService;
    private static RouteService routeService;
    private static BookingService bookingService;
    private static RefundService refundService;
    private static SearchService searchService;
    private static CacheService cacheService;
    private static NavigationStack navStack;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize services
        userService = new UserService();
        routeService = new RouteService();
        bookingService = new BookingService(routeService, userService);
        refundService = new RefundService(bookingService, 20); // circular queue capacity 20
        searchService = new SearchService(routeService);
        cacheService = new CacheService(5, routeService); // LRU cache capacity 5
        navStack = new NavigationStack(50);

        System.out.println("\n  Welcome to TravelFlow!");
        System.out.println("  Type menu numbers to navigate.\n");

        boolean running = true;
        while (running) {
            Display.printMainMenu();
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> handleUserMenu(sc);
                case "2" -> handleRouteMenu(sc);
                case "3" -> handleBookingMenu(sc);
                case "4" -> handleWaitlistMenu(sc);
                case "5" -> handleQueueMenu(sc);
                case "6" -> handleRefundMenu(sc);
                case "7" -> handlePriorityMenu(sc);
                case "8" -> handleBenchmarkMenu(sc);
                case "9" -> handleCacheMenu(sc);
                case "10" -> handleNavMenu(sc);
                case "0" -> {
                    System.out.println("\n  Thank you for using TravelFlow. Goodbye!\n");
                    running = false;
                }
                default -> System.out.println("  Invalid option. Try again.");
            }
        }
        sc.close();
    }

    // ==================== 1. USER MANAGEMENT ====================
    private static void handleUserMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printUserMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> userService.registerUser(sc);
                case "2" -> userService.viewProfile(sc);
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 2. ROUTE MANAGEMENT ====================
    private static void handleRouteMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printRouteMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> routeService.addRoute(sc);
                case "2" -> routeService.viewAllRoutes();
                case "3" -> routeService.searchRoutes(sc);
                case "4" -> routeService.sortByPrice();
                case "5" -> routeService.sortByDeparture();
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 3. BOOKING MANAGEMENT ====================
    private static void handleBookingMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printBookingMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> bookingService.bookTicket(sc);
                case "2" -> bookingService.cancelBooking(sc);
                case "3" -> bookingService.viewHistory(sc);
                case "4" -> bookingService.undoLastAction();
                case "5" -> bookingService.viewSeatMap(sc);
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 4. WAITLIST MANAGEMENT ====================
    private static void handleWaitlistMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printWaitlistMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> bookingService.addToWaitlist(sc);
                case "2" -> bookingService.viewWaitlist(sc);
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 5. QUEUE PROCESSING ====================
    private static void handleQueueMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printQueueMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> bookingService.viewQueue();
                case "2" -> bookingService.processNext();
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 6. REFUND PROCESSING ====================
    private static void handleRefundMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printRefundMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> refundService.requestRefund(sc);
                case "2" -> refundService.processNextRefund();
                case "3" -> refundService.viewRefundQueue();
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 7. PRIORITY SERVICES ====================
    private static void handlePriorityMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printPriorityMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> searchService.submitServiceRequest(sc);
                case "2" -> searchService.processHighestPriority();
                case "3" -> searchService.findTopKCheapest(sc);
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 8. BENCHMARKING ====================
    private static void handleBenchmarkMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printBenchmarkMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> ComplexityAnalyzer.benchmarkSearch(
                        routeService.getRoutes(), routeService.getRouteCount());
                case "2" -> ComplexityAnalyzer.benchmarkSort(
                        routeService.getRoutes(), routeService.getRouteCount());
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 9. CACHE MANAGEMENT ====================
    private static void handleCacheMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printCacheMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> cacheService.lookupCachedRoute(sc);
                case "2" -> cacheService.displayCache();
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }

    // ==================== 10. ADMIN NAVIGATION ====================
    private static void handleNavMenu(Scanner sc) {
        boolean back = false;
        while (!back) {
            Display.printNavMenu();
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1" -> {
                    System.out.print("  Enter page name: ");
                    String page = sc.nextLine().trim();
                    navStack.push(page);
                    System.out.println("  [NAV] Navigated to: " + page);
                }
                case "2" -> {
                    String page = navStack.pop();
                    if (page == null) System.out.println("  [NAV] No page to go back to.");
                    else System.out.println("  [NAV] Went back from: " + page
                            + " | Current: " + (navStack.peek() != null ? navStack.peek() : "Home"));
                }
                case "3" -> navStack.display();
                case "0" -> back = true;
                default -> System.out.println("  Invalid option.");
            }
        }
    }
}
