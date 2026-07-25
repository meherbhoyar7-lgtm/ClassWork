package com.travelflow.datastructures;

import com.travelflow.model.RefundRequest;

/**
 * Array-based circular queue for time-slotted refund processing.
 *
 * DSA: Circular Queues (M4 – CO4)
 */
public class CircularQueue {

    private RefundRequest[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public CircularQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new RefundRequest[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    /** Enqueues a refund request. Returns false if full. */
    public boolean enqueue(RefundRequest request) {
        if (isFull()) {
            System.out.println("  [ERROR] Refund queue is full. Cannot enqueue.");
            return false;
        }
        rear = (rear + 1) % capacity;
        queue[rear] = request;
        size++;
        return true;
    }

    /** Dequeues the next refund request. Returns null if empty. */
    public RefundRequest dequeue() {
        if (isEmpty()) return null;
        RefundRequest data = queue[front];
        queue[front] = null;
        front = (front + 1) % capacity;
        size--;
        return data;
    }

    /** Peeks at the front refund request. */
    public RefundRequest peek() {
        if (isEmpty()) return null;
        return queue[front];
    }

    /** Checks if queue is empty. */
    public boolean isEmpty() { return size == 0; }

    /** Checks if queue is full. */
    public boolean isFull() { return size == capacity; }

    /** Returns current size. */
    public int size() { return size; }

    /** Displays all elements in the circular queue. */
    public void display() {
        if (isEmpty()) {
            System.out.println("  (refund queue is empty)");
            return;
        }
        System.out.println("  --- Refund Circular Queue (capacity=" + capacity + ", size=" + size + ") ---");
        int idx = front;
        for (int i = 0; i < size; i++) {
            System.out.println("  Slot " + idx + ": " + queue[idx]);
            idx = (idx + 1) % capacity;
        }
    }
}