package com.travelflow.service;

import com.travelflow.datastructures.CircularQueue;
import com.travelflow.model.Booking;
import com.travelflow.model.RefundRequest;
import com.travelflow.util.IDGenerator;

import java.util.Scanner;

/**
 * Manages refund requests via a circular queue.
 *
 * DSA: Circular Queues (M4 – CO4)
 */
public class RefundService {

    private final CircularQueue refundQueue;
    private final BookingService bookingService;

    public RefundService(BookingService bookingService, int capacity) {
        this.refundQueue = new CircularQueue(capacity);
        this.bookingService = bookingService;
    }

    /** Request a refund for a cancelled booking. */
    public void requestRefund(Scanner sc) {
        System.out.print("  Enter Booking ID: ");
        String bookingId = sc.nextLine().trim();
        Booking booking = bookingService.getBooking(bookingId);
        if (booking == null) {
            System.out.println("  [ERROR] Booking not found.");
            return;
        }
        if (!booking.getStatus().equals("CANCELLED")) {
            System.out.println("  [ERROR] Booking is not cancelled. Cancel it first.");
            return;
        }
        System.out.print("  Refund priority (1-10): ");
        int priority = Integer.parseInt(sc.nextLine().trim());

        String refundId = IDGenerator.nextRefundId();
        RefundRequest request = new RefundRequest(refundId, bookingId, booking.getPrice(), priority,
                System.currentTimeMillis());
        if (refundQueue.enqueue(request)) {
            System.out.println("  [SUCCESS] Refund request " + refundId + " queued.");
        }
    }

    /** Process the next refund in the circular queue. */
    public void processNextRefund() {
        RefundRequest request = refundQueue.dequeue();
        if (request == null) {
            System.out.println("  [INFO] No refund requests to process.");
            return;
        }
        System.out.println("  [REFUND PROCESSED] " + request);
        System.out.printf("  Rs.%.2f refunded for booking %s%n", request.getAmount(), request.getBookingId());
    }

    /** View all pending refund requests. */
    public void viewRefundQueue() {
        refundQueue.display();
    }
}