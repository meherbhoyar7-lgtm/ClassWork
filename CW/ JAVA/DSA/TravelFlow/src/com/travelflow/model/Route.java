package com.travelflow.model;

/**
 * Represents a travel route (flight / train / bus).
 */
public class Route {

    private String routeCode;
    private String source;
    private String destination;
    private String transportType; // FLIGHT, TRAIN, BUS
    private String departureTime; // HH:mm format
    private String arrivalTime;   // HH:mm format
    private double price;
    private int totalSeats;

    public Route(String routeCode, String source, String destination,
                 String transportType, String departureTime, String arrivalTime,
                 double price, int totalSeats) {
        this.routeCode = routeCode;
        this.source = source;
        this.destination = destination;
        this.transportType = transportType;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.totalSeats = totalSeats;
    }

    // -------- Getters & Setters --------

    public String getRouteCode() { return routeCode; }
    public void setRouteCode(String routeCode) { this.routeCode = routeCode; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getTransportType() { return transportType; }
    public void setTransportType(String transportType) { this.transportType = transportType; }

    public String getDepartureTime() { return departureTime; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }

    public String getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    @Override
    public String toString() {
        return String.format("| %-10s | %-12s | %-12s | %-7s | %s-%s | Rs.%-8.2f | %d seats |",
                routeCode, source, destination, transportType,
                departureTime, arrivalTime, price, totalSeats);
    }
}