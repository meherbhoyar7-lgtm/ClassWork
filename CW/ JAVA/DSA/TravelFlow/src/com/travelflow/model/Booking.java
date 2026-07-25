package com.travelflow.model;

/**
 * Represents a single booking record.
 */
public class Booking {

    private String bookingId;
    private String userId;
    private String routeCode;
    private int seatNumber;
    private String status; // CONFIRMED, CANCELLED, WAITLISTED
    private long timestamp;
    private double price;

    public Booking(String bookingId, String userId, String routeCode,
                   int seatNumber, String status, long timestamp, double price) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.routeCode = routeCode;
        this.seatNumber = seatNumber;
        this.status = status;
        this.timestamp = timestamp;
        this.price = price;
    }

    // -------- Getters & Setters --------

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getRouteCode() { return routeCode; }
    public void setRouteCode(String routeCode) { this.routeCode = routeCode; }

    public int getSeatNumber() { return seatNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("| %-10s | %-8s | %-10s | Seat %-3d | %-10s | Rs.%-8.2f |",
                bookingId, userId, routeCode, seatNumber, status, price);
    }
}