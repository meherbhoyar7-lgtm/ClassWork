package com.travelflow.services;

import com.travelflow.models.*;
import com.travelflow.datastructures.*;
import java.util.HashMap;
import java.util.Map;

/**
 * BookingService - Manages ticket bookings and cancellations
 * Integrates multiple DSA concepts:
 * - Linked Lists for booking history
 * - Stacks for undo operations
 * - Circular Queues for refund processing
 * - Hash Maps for O(1) lookups
 */
public class BookingService {

    private Booking[] bookings; // Array for seat tracking
    private int count = 0;
    private int idCounter = 1;
    
    private BookingLinkedList bookingHistory; // Doubly Linked List for history
    private Stack<String> undoStack; // Stack for undo operations
    private Map<String, Booking> bookingMap; // Hash Map for O(1) booking lookup
    private Map<String, WaitlistLinkedList> routeWaitlists; // Waitlists per route
    
    private RouteService routeService;
    private RefundService refundService;

    public BookingService(RouteService rs) {
        bookings = new Booking[100];
        this.routeService = rs;
        this.bookingHistory = new BookingLinkedList();
        this.undoStack = new Stack<>();
        this.bookingMap = new HashMap<>();
        this.routeWaitlists = new HashMap<>();
    }

    public void setRefundService(RefundService rs) {
        this.refundService = rs;
    }

    /**
     * Book a seat - O(1) for seat booking, O(log n) for checks
     */
    public void bookSeat(String userId, String routeId, int seatIndex, String name) {
        Route r = routeService.getRouteById(routeId);

        if (r == null) {
            System.out.println("❌ Route not found!");
            return;
        }

        Seat s = r.getSeat(seatIndex);

        if (s == null || s.isBooked()) {
            System.out.println("❌ Seat Not Available! Adding to waitlist...");
            addToWaitlist(userId, name, routeId);
            return;
        }

        s.book();
        String bid = "B" + idCounter++;

        Booking b = new Booking(bid, userId, name, r, s);

        if (count < bookings.length) {
            bookings[count++] = b;
            bookingHistory.add(b); // O(1) add to linked list
            bookingMap.put(bid, b); // O(1) add to hash map
            undoStack.push(bid); // O(1) push to undo stack

            System.out.println("\n✅ Booking Successful!");
            b.printTicket();
        } else {
            System.out.println("❌ Booking system full!");
        }
    }

    /**
     * Add passenger to waitlist - O(1)
     */
    public void addToWaitlist(String userId, String passengerName, String routeId) {
        if (!routeWaitlists.containsKey(routeId)) {
            routeWaitlists.put(routeId, new WaitlistLinkedList());
        }
        
        routeWaitlists.get(routeId).add(userId, passengerName);
        System.out.println("⏳ Added to waitlist for route: " + routeId);
    }

    /**
     * Display all bookings
     */
    public void displayBookings() {
        bookingHistory.display();
    }

    /**
     * Display booking history in reverse
     */
    public void displayBookingsReverse() {
        bookingHistory.displayReverse();
    }

    /**
     * Find booking by ID - O(1) using hash map
     */
    public Booking findBooking(String id) {
        return bookingMap.get(id);
    }

    /**
     * Get all bookings for a user - O(n)
     */
    public BookingLinkedList getBookingsByUser(String userId) {
        return bookingHistory.findByUserId(userId);
    }

    /**
     * Cancel booking - O(n) for array traversal, O(1) for hash map/linked list operations
     */
    public void cancelBooking(String id) {
        Booking booking = bookingMap.get(id);

        if (booking == null) {
            System.out.println("❌ Booking Not Found!");
            return;
        }

        // Release the seat
        booking.getSeat().cancel();

        // Remove from all data structures
        for (int i = 0; i < count; i++) {
            if (bookings[i].getBookingId().equals(id)) {
                for (int j = i; j < count - 1; j++) {
                    bookings[j] = bookings[j + 1];
                }
                bookings[count - 1] = null;
                count--;
                break;
            }
        }

        bookingHistory.remove(id); // O(n) for linked list
        bookingMap.remove(id); // O(1)

        // Initiate refund
        if (refundService != null) {
            refundService.initiateRefund(booking, "Customer requested cancellation");
        }

        // Offer seat to first waitlisted passenger
        offerWaitlistSeat(booking.getRouteId());

        System.out.println("✅ Booking Cancelled Successfully!");
    }

    /**
     * Offer seat to first person on waitlist - O(1)
     */
    private void offerWaitlistSeat(String routeId) {
        if (!routeWaitlists.containsKey(routeId)) {
            return;
        }

        WaitlistLinkedList waitlist = routeWaitlists.get(routeId);
        String nextUserId = waitlist.peek();

        if (nextUserId != null) {
            System.out.println("📢 Offering seat to next waitlisted passenger: " + nextUserId);
            waitlist.remove();
        }
    }

    /**
     * Undo last booking - O(1)
     */
    public void undoLastBooking() {
        String bookingId = undoStack.pop();

        if (bookingId == null) {
            System.out.println("❌ No bookings to undo!");
            return;
        }

        cancelBooking(bookingId);
        System.out.println("↩️ Last booking undone!");
    }

    /**
     * Display booking history navigation
     */
    public void showUndoHistory() {
        System.out.println("\n↩️ Undo History (Most Recent First):");
        undoStack.printAll();
    }

    /**
     * Display waitlist for a specific route
     */
    public void displayRouteWaitlist(String routeId) {
        if (!routeWaitlists.containsKey(routeId)) {
            System.out.println("📭 No waitlist for route: " + routeId);
            return;
        }

        routeWaitlists.get(routeId).display();
    }

    /**
     * Get total bookings
     */
    public int getTotalBookings() {
        return count;
    }

    /**
     * Get available seats count for a route
     */
    public int getAvailableSeats(String routeId) {
        Route route = routeService.getRouteById(routeId);
        if (route == null) return 0;

        int available = 0;
        for (int i = 0; i < route.getTotalSeats(); i++) {
            if (!route.getSeat(i).isBooked()) {
                available++;
            }
        }
        return available;
    }

    /**
     * Display booking statistics
     */
    public void displayStats() {
        System.out.println("\n📊 Booking Statistics:");
        System.out.println("   Total Bookings: " + count);
        System.out.println("   Booking History Size: " + bookingHistory.size());
        System.out.println("   Pending Undos: " + undoStack.size());
        System.out.println("   Routes with Waitlist: " + routeWaitlists.size());
        
        int totalWaitlisted = 0;
        for (WaitlistLinkedList waitlist : routeWaitlists.values()) {
            totalWaitlisted += waitlist.size();
        }
        System.out.println("   Total Waitlisted Passengers: " + totalWaitlisted);
    }
}