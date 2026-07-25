package com.travelflow.services;

import com.travelflow.datastructures.CircularRefundQueue;
import com.travelflow.models.Booking;
import com.travelflow.models.RefundRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * RefundService - Manages booking cancellations and refund processing
 * Uses Circular Queue for batch processing and Hash Map for tracking
 */
public class RefundService {

    private CircularRefundQueue refundQueue; // Circular Queue for batch processing
    private Map<String, RefundRequest> refundMap; // Hash Map for O(1) tracking
    private int refundCounter = 1;

    public RefundService(int capacity) {
        this.refundQueue = new CircularRefundQueue(capacity);
        this.refundMap = new HashMap<>();
    }

    /**
     * Initiate refund for booking - O(1)
     */
    public boolean initiateRefund(Booking booking, String reason) {
        String refundId = "R" + refundCounter++;
        double refundAmount = 1000.0; // Simulated refund amount
        
        RefundRequest request = new RefundRequest(
            refundId,
            booking.getBookingId(),
            booking.getUserId(),
            refundAmount,
            reason
        );

        if (refundQueue.enqueue(booking)) {
            refundMap.put(refundId, request);
            System.out.println("💳 Refund initiated: " + refundId);
            return true;
        }
        return false;
    }

    /**
     * Process single refund from queue - O(1)
     */
    public void processRefund() {
        Booking booking = refundQueue.dequeue();

        if (booking != null) {
            System.out.println("✅ Refund Processed for: " + booking.getBookingId());
        } else {
            System.out.println("📭 No pending refunds");
        }
    }

    /**
     * Process all pending refunds (batch processing) - O(n)
     */
    public void processPendingRefunds() {
        if (refundQueue.isEmpty()) {
            System.out.println("📭 No pending refunds to process");
            return;
        }
        refundQueue.processBatch();
    }

    /**
     * Get refund status by refund ID - O(1)
     */
    public RefundRequest getRefundStatus(String refundId) {
        return refundMap.get(refundId);
    }

    /**
     * Display pending refunds in queue
     */
    public void displayPendingRefunds() {
        refundQueue.displayPending();
    }

    /**
     * Get queue size
     */
    public int getPendingRefundCount() {
        return refundQueue.size();
    }

    /**
     * Check if refund queue is full
     */
    public boolean isRefundQueueFull() {
        return refundQueue.isFull();
    }
}