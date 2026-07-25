package com.travelflow.datastructures;

import com.travelflow.models.Booking;

/**
 * Doubly Linked List for Booking History Management
 * Maintains chronological booking records for users
 * Supports bidirectional traversal for forward and reverse chronology
 */
public class BookingLinkedList {

    class Node {
        Booking data;
        Node prev;
        Node next;

        Node(Booking data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public BookingLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Add booking at end - O(1)
     */
    public void add(Booking b) {
        Node n = new Node(b);
        
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        size++;
    }

    /**
     * Remove booking by ID - O(n)
     */
    public Booking remove(String id) {
        Node t = head;

        while (t != null) {
            if (t.data.getBookingId().equals(id)) {
                Booking booking = t.data;

                if (t.prev != null)
                    t.prev.next = t.next;
                else
                    head = t.next;

                if (t.next != null)
                    t.next.prev = t.prev;
                else
                    tail = t.prev;

                size--;
                return booking;
            }

            t = t.next;
        }

        return null;
    }

    /**
     * Find booking by ID - O(n)
     */
    public Booking findById(String id) {
        Node t = head;

        while (t != null) {
            if (t.data.getBookingId().equals(id)) {
                return t.data;
            }
            t = t.next;
        }

        return null;
    }

    /**
     * Get all bookings for a user - O(n)
     */
    public BookingLinkedList findByUserId(String userId) {
        BookingLinkedList userBookings = new BookingLinkedList();
        Node t = head;

        while (t != null) {
            if (t.data.getUserId().equals(userId)) {
                userBookings.add(t.data);
            }
            t = t.next;
        }

        return userBookings;
    }

    public void display() {
        if (head == null) {
            System.out.println("📭 No Bookings Found!");
            return;
        }

        System.out.println("\n📋 Booking History (" + size + " total):");
        Node t = head;
        int count = 1;

        while (t != null) {
            Booking b = t.data;

            System.out.println(
                    count + ". " + b.getBookingId() + " | " +
                            b.getUserId() + " | " +
                            b.getRouteId() + " | " +
                            b.getPassengerName() + " | " +
                            b.getSeatInfo()
            );

            t = t.next;
            count++;
        }
    }

    /**
     * Display in reverse order
     */
    public void displayReverse() {
        if (tail == null) {
            System.out.println("📭 No Bookings Found!");
            return;
        }

        System.out.println("\n📋 Booking History (Reverse) (" + size + " total):");
        Node t = tail;
        int count = 1;

        while (t != null) {
            Booking b = t.data;

            System.out.println(
                    count + ". " + b.getBookingId() + " | " +
                            b.getUserId() + " | " +
                            b.getRouteId() + " | " +
                            b.getPassengerName() + " | " +
                            b.getSeatInfo()
            );

            t = t.prev;
            count++;
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}