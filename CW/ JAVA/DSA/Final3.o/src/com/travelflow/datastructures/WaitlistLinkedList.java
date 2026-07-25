package com.travelflow.datastructures;

/**
 * Singly Linked List for Booking Waitlist Management
 * Maintains FIFO order for passengers waiting for available seats
 */
public class WaitlistLinkedList {

    class Node {
        String userId;
        String passengerName;
        Node next;
        
        Node(String userId, String passengerName) { 
            this.userId = userId;
            this.passengerName = passengerName;
        }
    }

    private Node head, tail;
    private int size;

    public WaitlistLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Add passenger to waitlist - O(1)
     */
    public void add(String userId, String passengerName) {
        Node newNode = new Node(userId, passengerName);
        if(head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    /**
     * Remove first passenger from waitlist (FIFO) - O(1)
     */
    public String remove() {
        if(head == null) return null;
        String id = head.userId;
        head = head.next;
        if(head == null) tail = null;
        size--;
        return id;
    }

    /**
     * Get first passenger without removing
     */
    public String peek() {
        if (head == null) return null;
        return head.userId;
    }

    /**
     * Check if waitlist is empty
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Get waitlist size
     */
    public int size() {
        return size;
    }

    /**
     * Remove specific passenger from waitlist - O(n)
     */
    public boolean removeByUserId(String userId) {
        if (head == null) return false;

        if (head.userId.equals(userId)) {
            head = head.next;
            if (head == null) tail = null;
            size--;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.userId.equals(userId)) {
                current.next = current.next.next;
                if (current.next == null) tail = current;
                size--;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    /**
     * Display entire waitlist
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("📭 Waitlist is empty");
            return;
        }

        System.out.println("\n⏳ Route Waitlist (" + size + " passengers):");
        Node current = head;
        int position = 1;

        while (current != null) {
            System.out.println(position + ". User: " + current.userId + " | Passenger: " + current.passengerName);
            current = current.next;
            position++;
        }
    }
}