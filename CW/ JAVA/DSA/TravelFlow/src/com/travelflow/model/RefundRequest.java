package com.travelflow.model;

/**
 * Represents a refund request tied to a cancelled booking.
 */
public class RefundRequest {

    private String requestId;
    private String bookingId;
    private double amount;
    private int priority; // higher number = higher priority
    private long timestamp;

    public RefundRequest(String requestId, String bookingId, double amount,
                         int priority, long timestamp) {
        this.requestId = requestId;
        this.bookingId = bookingId;
        this.amount = amount;
        this.priority = priority;
        this.timestamp = timestamp;
    }

    // -------- Getters & Setters --------

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    @Override
    public String toString() {
        return String.format("| %-10s | %-10s | Rs.%-8.2f | Priority: %-2d |",
                requestId, bookingId, amount, priority);
    }
}