package com.travelflow.data;

import com.travelflow.models.*;
import com.travelflow.services.RouteService;

/**
 * RouteData - Initial data loader with comprehensive route inventory
 * Simulates real-world travel network
 */
public class RouteData {

    public static void loadRoutes(RouteService rs){

        // ========== TRAIN ROUTES ==========
        Seat[] trainSeats1 = {
                new Seat("B1","1","Lower","3AC"),
                new Seat("B1","2","Middle","3AC"),
                new Seat("B1","3","Upper","3AC"),
                new Seat("S1","10","Lower","Sleeper"),
                new Seat("S1","11","Upper","Sleeper"),
                new Seat("S2","20","Lower","Sleeper"),
                new Seat("B2","4","Lower","3AC"),
                new Seat("B2","5","Middle","3AC")
        };

        Seat[] trainSeats2 = {
                new Seat("F","1","Lower","Firstclass"),
                new Seat("F","2","Upper","Firstclass"),
                new Seat("A1","5","Lower","AC"),
                new Seat("A1","6","Middle","AC"),
                new Seat("A2","10","Upper","AC")
        };

        // ========== FLIGHT ROUTES ==========
        Seat[] flightSeats1 = {
                new Seat("FC","1A","Window","First Class"),
                new Seat("FC","1B","Middle","First Class"),
                new Seat("B","5C","Aisle","Business"),
                new Seat("B","5D","Window","Business"),
                new Seat("E","20D","Middle","Economy"),
                new Seat("E","20E","Aisle","Economy"),
                new Seat("E","21F","Window","Economy")
        };

        Seat[] flightSeats2 = {
                new Seat("B","2A","Window","Business"),
                new Seat("B","2B","Aisle","Business"),
                new Seat("E","15A","Window","Economy"),
                new Seat("E","15B","Middle","Economy"),
                new Seat("E","15C","Aisle","Economy")
        };

        // ========== BUS ROUTES ==========
        Seat[] busSeats1 = {
                new Seat("Upper","U1","Sleeper","AC"),
                new Seat("Upper","U2","Sleeper","AC"),
                new Seat("Lower","L1","Window","AC"),
                new Seat("Lower","L2","Window","Non-AC"),
                new Seat("Lower","L3","Aisle","Non-AC")
        };

        Seat[] busSeats2 = {
                new Seat("Upper","U1","Sleeper","Volvo"),
                new Seat("Upper","U2","Sleeper","Volvo"),
                new Seat("Upper","U3","Sleeper","Volvo"),
                new Seat("Lower","L1","Window","Standard"),
                new Seat("Lower","L2","Aisle","Standard")
        };

        // ========== ADDING ROUTES ==========
        
        // Train Routes
        rs.addRoute(new Route("T1","Train","Delhi","Goa","03:00","21:00",trainSeats1));
        rs.addRoute(new Route("T2","Train","Mumbai","Delhi","10:00","08:00",trainSeats2));
        
        // Flight Routes
        rs.addRoute(new Route("F1","Flight","Mumbai","Delhi","10:00","12:00",flightSeats1));
        rs.addRoute(new Route("F2","Flight","Bangalore","Hyderabad","14:30","16:00",flightSeats2));
        
        // Bus Routes
        rs.addRoute(new Route("B1","Bus","Pune","Goa","18:00","06:00",busSeats1));
        rs.addRoute(new Route("B2","Bus","Chennai","Bangalore","19:30","06:00",busSeats2));

        System.out.println("✅ Route data loaded successfully!");
        System.out.println("📊 Total routes initialized: 6");
        System.out.println("   • Trains: 2");
        System.out.println("   • Flights: 2");
        System.out.println("   • Buses: 2\n");
    }
}