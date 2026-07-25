package com.travelflow.datastructures;

import com.travelflow.models.Booking;

/**
 * Circular Queue for Time-Slotted Refund Processing
 * Processes refunds in batches at regular intervals
 * Time Complexity: O(1) for enqueue/dequeue operations
 */
public class CircularRefundQueue {

    private Booking[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public CircularRefundQueue(int capacity) {
        this.capacity = capacity;
        queue = new Booking[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    /**
     * Add booking to refund queue - O(1)
     */
    public boolean enqueue(Booking booking) {
        if(size == capacity) {
            System.out.println("❌ Refund Queue is Full!");
            return false;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = booking;
        size++;

        System.out.println("✅ Added to Refund Queue: " + booking.getBookingId());
        return true;
    }

    /**
     * Process refund - O(1)
     */
    public Booking dequeue() {
        if(size == 0) {
            return null;
        }

        Booking booking = queue[front];
        queue[front] = null;
        front = (front + 1) % capacity;
        size--;

        return booking;
    }

    /**
     * Peek at front without removing
     */
    public Booking peek() {
        if (isEmpty()) {
            return null;
        }
        return queue[front];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    /**
     * Process all pending refunds in batch
     */
    public void processBatch() {
        System.out.println("\n🔄 Processing Refund Batch (" + size + " pending)...");
        
        int processed = 0;
        while (!isEmpty()) {
            Booking booking = dequeue();
            if (booking != null) {
                booking.getSeat().cancel();
                processed++;
                System.out.println("💰 Refund processed for booking: " + booking.getBookingId());
            }
        }
        
        System.out.println("✅ Batch processing complete! Processed: " + processed + " refunds\n");
    }

    /**
     * Display all pending refunds
     */
    public void displayPending() {
        if (isEmpty()) {
            System.out.println("📭 No pending refunds");
            return;
        }
        
        System.out.println("\n💰 Pending Refunds (" + size + "):");
        int idx = front;
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + queue[idx].toString());
            idx = (idx + 1) % capacity;
        }
    }
}