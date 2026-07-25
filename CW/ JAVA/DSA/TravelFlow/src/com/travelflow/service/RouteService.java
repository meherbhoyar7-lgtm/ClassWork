package com.travelflow.service;

import com.travelflow.algorithm.SearchAlgorithms;
import com.travelflow.algorithm.SortingAlgorithms;
import com.travelflow.datastructures.HashMap;
import com.travelflow.datastructures.SeatArray;
import com.travelflow.model.Route;

import java.util.Scanner;

/**
 * Manages routes – add, view, search, sort.
 * Maintains a resizable array of routes and a hashmap for quick code-based lookup.
 */
public class RouteService {

    private Route[] routes;
    private int routeCount;
    private int capacity;
    private final HashMap<String, Route> routeMap;        // routeCode → Route
    private final HashMap<String, SeatArray> seatMaps;    // routeCode → SeatArray

    public RouteService() {
        this.capacity = 200;
        this.routes = new Route[capacity];
        this.routeCount = 0;
        this.routeMap = new HashMap<>(128);
        this.seatMaps = new HashMap<>(128);
        preloadRoutes();
    }

    /**
     * Preloads 100 realistic Indian travel routes across FLIGHT, TRAIN, and BUS.
     * Users only need to select from these – no manual entry required.
     */
    private void preloadRoutes() {
        // ======================== FLIGHTS (FL101 – FL040) ========================
        // Metro routes – major city pairs
        addRouteInternal(new Route("FL101", "Mumbai",     "Delhi",       "FLIGHT", "06:00", "08:15", 4500,  180));
        addRouteInternal(new Route("FL102", "Delhi",      "Mumbai",      "FLIGHT", "09:30", "11:45", 4700,  180));
        addRouteInternal(new Route("FL103", "Bangalore",  "Delhi",       "FLIGHT", "07:00", "09:45", 5200,  160));
        addRouteInternal(new Route("FL104", "Delhi",      "Bangalore",   "FLIGHT", "14:00", "16:45", 5000,  160));
        addRouteInternal(new Route("FL105", "Mumbai",     "Bangalore",   "FLIGHT", "08:30", "10:00", 3800,  150));
        addRouteInternal(new Route("FL106", "Bangalore",  "Mumbai",      "FLIGHT", "11:00", "12:30", 3600,  150));
        addRouteInternal(new Route("FL107", "Hyderabad",  "Delhi",       "FLIGHT", "06:30", "08:50", 4800,  170));
        addRouteInternal(new Route("FL108", "Delhi",      "Hyderabad",   "FLIGHT", "15:00", "17:20", 4600,  170));
        addRouteInternal(new Route("FL109", "Chennai",    "Mumbai",      "FLIGHT", "05:45", "07:55", 4200,  160));
        addRouteInternal(new Route("FL110", "Mumbai",     "Chennai",     "FLIGHT", "13:00", "15:10", 4000,  160));
        addRouteInternal(new Route("FL111", "Kolkata",    "Delhi",       "FLIGHT", "07:15", "09:30", 5100,  180));
        addRouteInternal(new Route("FL112", "Delhi",      "Kolkata",     "FLIGHT", "16:00", "18:15", 4900,  180));
        addRouteInternal(new Route("FL113", "Pune",       "Delhi",       "FLIGHT", "08:00", "10:20", 4400,  140));
        addRouteInternal(new Route("FL114", "Delhi",      "Pune",        "FLIGHT", "12:30", "14:50", 4300,  140));
        addRouteInternal(new Route("FL115", "Chennai",    "Bangalore",   "FLIGHT", "09:00", "10:00", 2800,  120));
        addRouteInternal(new Route("FL116", "Bangalore",  "Chennai",     "FLIGHT", "17:00", "18:00", 2600,  120));
        addRouteInternal(new Route("FL117", "Hyderabad",  "Mumbai",      "FLIGHT", "06:00", "07:30", 3500,  150));
        addRouteInternal(new Route("FL118", "Mumbai",     "Hyderabad",   "FLIGHT", "19:00", "20:30", 3400,  150));
        addRouteInternal(new Route("FL119", "Kolkata",    "Bangalore",   "FLIGHT", "10:00", "12:45", 5800,  160));
        addRouteInternal(new Route("FL120", "Bangalore",  "Kolkata",     "FLIGHT", "14:30", "17:15", 5600,  160));
        addRouteInternal(new Route("FL121", "Ahmedabad",  "Delhi",       "FLIGHT", "07:30", "09:00", 3200,  140));
        addRouteInternal(new Route("FL122", "Delhi",      "Ahmedabad",   "FLIGHT", "18:00", "19:30", 3100,  140));
        addRouteInternal(new Route("FL123", "Jaipur",     "Mumbai",      "FLIGHT", "08:00", "10:00", 3900,  130));
        addRouteInternal(new Route("FL124", "Mumbai",     "Jaipur",      "FLIGHT", "15:30", "17:30", 3700,  130));
        addRouteInternal(new Route("FL125", "Goa",        "Delhi",       "FLIGHT", "11:00", "13:30", 5500,  120));
        addRouteInternal(new Route("FL126", "Delhi",      "Goa",         "FLIGHT", "07:00", "09:30", 5300,  120));
        addRouteInternal(new Route("FL127", "Lucknow",    "Mumbai",      "FLIGHT", "06:15", "08:30", 4100,  140));
        addRouteInternal(new Route("FL128", "Mumbai",     "Lucknow",     "FLIGHT", "20:00", "22:15", 4000,  140));
        addRouteInternal(new Route("FL129", "Chennai",    "Kolkata",     "FLIGHT", "08:45", "11:15", 5400,  150));
        addRouteInternal(new Route("FL130", "Kolkata",    "Chennai",     "FLIGHT", "13:00", "15:30", 5200,  150));
        addRouteInternal(new Route("FL131", "Pune",       "Bangalore",   "FLIGHT", "09:30", "11:00", 3300,  120));
        addRouteInternal(new Route("FL132", "Bangalore",  "Pune",        "FLIGHT", "16:30", "18:00", 3200,  120));
        addRouteInternal(new Route("FL133", "Hyderabad",  "Kolkata",     "FLIGHT", "07:00", "09:15", 5000,  140));
        addRouteInternal(new Route("FL134", "Kolkata",    "Hyderabad",   "FLIGHT", "12:00", "14:15", 4800,  140));
        addRouteInternal(new Route("FL135", "Delhi",      "Kochi",       "FLIGHT", "06:30", "09:45", 6200,  130));

        // ======================== TRAINS (TR201 – TR235) ========================
        // Long-distance & intercity Indian rail routes
        addRouteInternal(new Route("TR201", "Mumbai",     "Delhi",       "TRAIN",  "16:35", "08:15", 1800,  500));
        addRouteInternal(new Route("TR202", "Delhi",      "Mumbai",      "TRAIN",  "16:55", "08:35", 1800,  500));
        addRouteInternal(new Route("TR203", "Chennai",    "Delhi",       "TRAIN",  "06:10", "06:30", 2200,  450));
        addRouteInternal(new Route("TR204", "Delhi",      "Chennai",     "TRAIN",  "15:30", "15:50", 2200,  450));
        addRouteInternal(new Route("TR205", "Bangalore",  "Mumbai",      "TRAIN",  "20:00", "11:30", 1200,  400));
        addRouteInternal(new Route("TR206", "Mumbai",     "Bangalore",   "TRAIN",  "21:00", "12:30", 1200,  400));
        addRouteInternal(new Route("TR207", "Kolkata",    "Delhi",       "TRAIN",  "17:00", "10:00", 1600,  480));
        addRouteInternal(new Route("TR208", "Delhi",      "Kolkata",     "TRAIN",  "17:30", "10:30", 1600,  480));
        addRouteInternal(new Route("TR209", "Hyderabad",  "Bangalore",   "TRAIN",  "22:00", "06:30", 800,   350));
        addRouteInternal(new Route("TR210", "Bangalore",  "Hyderabad",   "TRAIN",  "22:30", "07:00", 800,   350));
        addRouteInternal(new Route("TR211", "Mumbai",     "Ahmedabad",   "TRAIN",  "06:00", "12:30", 600,   300));
        addRouteInternal(new Route("TR212", "Ahmedabad",  "Mumbai",      "TRAIN",  "14:00", "20:30", 600,   300));
        addRouteInternal(new Route("TR213", "Delhi",      "Jaipur",      "TRAIN",  "06:05", "10:30", 450,   350));
        addRouteInternal(new Route("TR214", "Jaipur",     "Delhi",       "TRAIN",  "15:00", "19:25", 450,   350));
        addRouteInternal(new Route("TR215", "Chennai",    "Bangalore",   "TRAIN",  "06:00", "11:00", 550,   380));
        addRouteInternal(new Route("TR216", "Bangalore",  "Chennai",     "TRAIN",  "14:00", "19:00", 550,   380));
        addRouteInternal(new Route("TR217", "Pune",       "Mumbai",      "TRAIN",  "07:15", "10:30", 350,   250));
        addRouteInternal(new Route("TR218", "Mumbai",     "Pune",        "TRAIN",  "17:00", "20:15", 350,   250));
        addRouteInternal(new Route("TR219", "Lucknow",    "Delhi",       "TRAIN",  "22:30", "05:30", 700,   400));
        addRouteInternal(new Route("TR220", "Delhi",      "Lucknow",     "TRAIN",  "23:00", "06:00", 700,   400));
        addRouteInternal(new Route("TR221", "Kolkata",    "Chennai",     "TRAIN",  "20:45", "14:30", 1500,  420));
        addRouteInternal(new Route("TR222", "Chennai",    "Kolkata",     "TRAIN",  "19:30", "13:15", 1500,  420));
        addRouteInternal(new Route("TR223", "Delhi",      "Varanasi",    "TRAIN",  "18:00", "06:00", 900,   450));
        addRouteInternal(new Route("TR224", "Varanasi",   "Delhi",       "TRAIN",  "19:00", "07:00", 900,   450));
        addRouteInternal(new Route("TR225", "Hyderabad",  "Mumbai",      "TRAIN",  "21:30", "09:00", 1100,  380));
        addRouteInternal(new Route("TR226", "Mumbai",     "Hyderabad",   "TRAIN",  "22:00", "09:30", 1100,  380));
        addRouteInternal(new Route("TR227", "Bangalore",  "Goa",         "TRAIN",  "23:00", "10:00", 950,   300));
        addRouteInternal(new Route("TR228", "Goa",        "Bangalore",   "TRAIN",  "18:00", "05:00", 950,   300));
        addRouteInternal(new Route("TR229", "Delhi",      "Agra",        "TRAIN",  "06:00", "08:00", 300,   350));
        addRouteInternal(new Route("TR230", "Agra",       "Delhi",       "TRAIN",  "17:00", "19:00", 300,   350));
        addRouteInternal(new Route("TR231", "Kolkata",    "Patna",       "TRAIN",  "07:00", "13:00", 500,   400));
        addRouteInternal(new Route("TR232", "Patna",      "Kolkata",     "TRAIN",  "14:00", "20:00", 500,   400));
        addRouteInternal(new Route("TR233", "Mumbai",     "Goa",         "TRAIN",  "23:05", "09:30", 850,   350));
        addRouteInternal(new Route("TR234", "Goa",        "Mumbai",      "TRAIN",  "17:30", "04:00", 850,   350));
        addRouteInternal(new Route("TR235", "Chennai",    "Hyderabad",   "TRAIN",  "19:00", "06:30", 750,   360));

        // ======================== BUSES (BS301 – BS330) ========================
        // Intercity bus routes – affordable, higher seat count
        addRouteInternal(new Route("BS301", "Mumbai",     "Pune",        "BUS",    "06:00", "10:00", 250,   45));
        addRouteInternal(new Route("BS302", "Pune",       "Mumbai",      "BUS",    "07:00", "11:00", 250,   45));
        addRouteInternal(new Route("BS303", "Bangalore",  "Chennai",     "BUS",    "22:00", "04:30", 500,   40));
        addRouteInternal(new Route("BS304", "Chennai",    "Bangalore",   "BUS",    "21:30", "04:00", 500,   40));
        addRouteInternal(new Route("BS305", "Hyderabad",  "Bangalore",   "BUS",    "21:00", "06:00", 750,   42));
        addRouteInternal(new Route("BS306", "Bangalore",  "Hyderabad",   "BUS",    "22:00", "07:00", 750,   42));
        addRouteInternal(new Route("BS307", "Delhi",      "Jaipur",      "BUS",    "05:30", "11:00", 350,   45));
        addRouteInternal(new Route("BS308", "Jaipur",     "Delhi",       "BUS",    "14:00", "19:30", 350,   45));
        addRouteInternal(new Route("BS309", "Delhi",      "Agra",        "BUS",    "06:00", "10:30", 200,   50));
        addRouteInternal(new Route("BS310", "Agra",       "Delhi",       "BUS",    "15:00", "19:30", 200,   50));
        addRouteInternal(new Route("BS311", "Mumbai",     "Goa",         "BUS",    "19:00", "06:00", 800,   40));
        addRouteInternal(new Route("BS312", "Goa",        "Mumbai",      "BUS",    "18:00", "05:00", 800,   40));
        addRouteInternal(new Route("BS313", "Bangalore",  "Goa",         "BUS",    "20:00", "06:30", 900,   38));
        addRouteInternal(new Route("BS314", "Goa",        "Bangalore",   "BUS",    "19:00", "05:30", 900,   38));
        addRouteInternal(new Route("BS315", "Chennai",    "Hyderabad",   "BUS",    "20:00", "06:30", 700,   42));
        addRouteInternal(new Route("BS316", "Hyderabad",  "Chennai",     "BUS",    "21:00", "07:30", 700,   42));
        addRouteInternal(new Route("BS317", "Pune",       "Bangalore",   "BUS",    "18:00", "07:00", 1100,  40));
        addRouteInternal(new Route("BS318", "Bangalore",  "Pune",        "BUS",    "19:00", "08:00", 1100,  40));
        addRouteInternal(new Route("BS319", "Mumbai",     "Ahmedabad",   "BUS",    "21:00", "05:30", 550,   45));
        addRouteInternal(new Route("BS320", "Ahmedabad",  "Mumbai",      "BUS",    "22:00", "06:30", 550,   45));
        addRouteInternal(new Route("BS321", "Delhi",      "Lucknow",     "BUS",    "20:00", "05:00", 600,   44));
        addRouteInternal(new Route("BS322", "Lucknow",    "Delhi",       "BUS",    "21:00", "06:00", 600,   44));
        addRouteInternal(new Route("BS323", "Hyderabad",  "Mumbai",      "BUS",    "17:00", "06:00", 1000,  40));
        addRouteInternal(new Route("BS324", "Mumbai",     "Hyderabad",   "BUS",    "18:00", "07:00", 1000,  40));
        addRouteInternal(new Route("BS325", "Kolkata",    "Patna",       "BUS",    "06:30", "14:00", 450,   44));
        addRouteInternal(new Route("BS326", "Patna",      "Kolkata",     "BUS",    "15:00", "22:30", 450,   44));
        addRouteInternal(new Route("BS327", "Jaipur",     "Ahmedabad",   "BUS",    "08:00", "16:00", 650,   42));
        addRouteInternal(new Route("BS328", "Ahmedabad",  "Jaipur",      "BUS",    "09:00", "17:00", 650,   42));
        addRouteInternal(new Route("BS329", "Delhi",      "Varanasi",    "BUS",    "17:00", "05:30", 800,   44));
        addRouteInternal(new Route("BS330", "Varanasi",   "Delhi",       "BUS",    "18:00", "06:30", 800,   44));

        System.out.println("  [SYSTEM] 100 predefined routes loaded (35 Flights, 35 Trains, 30 Buses).");
    }

    /** Add a new route via console input. */
    public void addRoute(Scanner sc) {
        System.out.print("  Route code (e.g., FL101): ");
        String code = sc.nextLine().trim().toUpperCase();
        if (routeMap.containsKey(code)) {
            System.out.println("  [ERROR] Route code already exists.");
            return;
        }
        System.out.print("  Source city: ");
        String source = sc.nextLine().trim();
        System.out.print("  Destination city: ");
        String dest = sc.nextLine().trim();
        System.out.print("  Transport type (FLIGHT/TRAIN/BUS): ");
        String type = sc.nextLine().trim().toUpperCase();
        System.out.print("  Departure time (HH:mm): ");
        String dep = sc.nextLine().trim();
        System.out.print("  Arrival time (HH:mm): ");
        String arr = sc.nextLine().trim();
        System.out.print("  Price (Rs): ");
        int price = Integer.parseInt(sc.nextLine().trim());
        System.out.print("  Total seats: ");
        int seats = Integer.parseInt(sc.nextLine().trim());

        Route route = new Route(code, source, dest, type, dep, arr, price, seats);
        addRouteInternal(route);
        System.out.println("  [SUCCESS] Route " + code + " added.");
    }

    /** Programmatic add (used internally / for preload). */
    public void addRouteInternal(Route route) {
        if (routeCount == capacity) {
            capacity *= 2;
            Route[] newArr = new Route[capacity];
            System.arraycopy(routes, 0, newArr, 0, routeCount);
            routes = newArr;
        }
        routes[routeCount++] = route;
        routeMap.put(route.getRouteCode(), route);
        seatMaps.put(route.getRouteCode(), new SeatArray(route.getTotalSeats()));
    }

    /** View all routes. */
    public void viewAllRoutes() {
        if (routeCount == 0) {
            System.out.println("  No routes available.");
            return;
        }
        System.out.println("  +------------+--------------+--------------+---------+-------------+--------------+---------+");
        for (int i = 0; i < routeCount; i++) {
            System.out.println("  " + routes[i]);
        }
        System.out.println("  +------------+--------------+--------------+---------+-------------+--------------+---------+");
        System.out.println("  Total routes: " + routeCount);
    }

    /** Search routes by source and destination (linear search). */
    public void searchRoutes(Scanner sc) {
        System.out.print("  Source city: ");
        String source = sc.nextLine().trim();
        System.out.print("  Destination city: ");
        String dest = sc.nextLine().trim();
        Route[] results = SearchAlgorithms.linearSearch(routes, routeCount, source, dest);
        if (results.length == 0) {
            System.out.println("  No routes found for " + source + " → " + dest);
            return;
        }
        System.out.println("  Found " + results.length + " route(s):");
        for (Route r : results) {
            System.out.println("  " + r);
        }
    }

    /** Sort routes by price using merge sort and display. */
    public void sortByPrice() {
        if (routeCount == 0) { System.out.println("  No routes to sort."); return; }
        long comps = SortingAlgorithms.mergeSortByPrice(routes, 0, routeCount - 1);
        System.out.println("  Routes sorted by price (ascending). Comparisons: " + comps);
        viewAllRoutes();
    }

    /** Sort routes by departure time using merge sort and display. */
    public void sortByDeparture() {
        if (routeCount == 0) { System.out.println("  No routes to sort."); return; }
        long comps = SortingAlgorithms.mergeSortByDeparture(routes, 0, routeCount - 1);
        System.out.println("  Routes sorted by departure time (ascending). Comparisons: " + comps);
        viewAllRoutes();
    }

    // -------- Accessors for other services --------

    public Route getRoute(String routeCode) { return routeMap.get(routeCode); }
    public SeatArray getSeatArray(String routeCode) { return seatMaps.get(routeCode); }
    public Route[] getRoutes() { return routes; }
    public int getRouteCount() { return routeCount; }
}