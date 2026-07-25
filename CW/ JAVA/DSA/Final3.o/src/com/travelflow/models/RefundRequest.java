package com.travelflow.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * RefundRequest Model for tracking cancellation and refund processing
 */
public class RefundRequest {
    private String refundId;
    private String bookingId;
    private String userId;
    private double refundAmount;
    private String status; // PENDING, PROCESSING, COMPLETED
    private LocalDateTime requestTime;
    private LocalDateTime processedTime;
    private String reason;

    public RefundRequest(String refundId, String bookingId, String userId, 
                        double refundAmount, String reason) {
        this.refundId = refundId;
        this.bookingId = bookingId;
        this.userId = userId;
        this.refundAmount = refundAmount;
        this.status = "PENDING";
        this.requestTime = LocalDateTime.now();
        this.reason = reason;
    }

    // Getters
    public String getRefundId() { return refundId; }
    public String getBookingId() { return bookingId; }
    public String getUserId() { return userId; }
    public double getRefundAmount() { return refundAmount; }
    public String getStatus() { return status; }
    public LocalDateTime getRequestTime() { return requestTime; }
    public LocalDateTime getProcessedTime() { return processedTime; }
    public String getReason() { return reason; }

    // Process refund
    public void process() {
        this.status = "COMPLETED";
        this.processedTime = LocalDateTime.now();
        System.out.println("✅ Refund " + refundId + " processed: ₹" + refundAmount);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return String.format(
            "%s | Booking: %s | Amount: ₹%.2f | Status: %s | Time: %s | Reason: %s",
            refundId, bookingId, refundAmount, status, 
            requestTime.format(formatter), reason
        );
    }
}
