package com.travelflow.datastructures;

import com.travelflow.model.Booking;

/**
 * Linked-list-based FIFO queue for processing booking requests.
 *
 * DSA: Queues (M4 – CO4)
 */
public class BookingQueue {

    private static class Node {
        Booking data;
        Node next;
        Node(Booking data) { this.data = data; this.next = null; }
    }

    private Node front;
    private Node rear;
    private int size;

    public BookingQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    /** Enqueues a booking request. O(1) */
    public void enqueue(Booking booking) {
        Node newNode = new Node(booking);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    /** Dequeues the next booking request. O(1) */
    public Booking dequeue() {
        if (front == null) return null;
        Booking data = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return data;
    }

    /** Peeks at the front booking. */
    public Booking peek() {
        if (front == null) return null;
        return front.data;
    }

    /** Checks if queue is empty. */
    public boolean isEmpty() { return size == 0; }

    /** Returns current size. */
    public int size() { return size; }

    /** Displays all elements in the queue. */
    public void display() {
        if (front == null) {
            System.out.println("  (queue is empty)");
            return;
        }
        System.out.println("  --- Front of Queue ---");
        Node curr = front;
        int idx = 1;
        while (curr != null) {
            System.out.println("  " + idx + ". " + curr.data);
            curr = curr.next;
            idx++;
        }
        System.out.println("  --- Rear ---");
    }
}