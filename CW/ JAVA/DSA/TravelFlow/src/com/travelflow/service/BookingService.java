package com.travelflow.service;

import com.travelflow.datastructures.*;
import com.travelflow.model.Booking;
import com.travelflow.model.Route;
import com.travelflow.model.User;
import com.travelflow.util.IDGenerator;

import java.util.Scanner;

/**
 * Manages ticket booking, cancellation, undo, seat allocation, and waitlists.
 */
public class BookingService {

    private final HashMap<String, Booking> bookingMap;                    // bookingId → Booking
    private final HashMap<String, SinglyLinkedList<Booking>> userHistory; // userId → booking history
    private final HashMap<String, DoublyLinkedList<String>> waitlists;   // routeCode → waitlisted userIds
    private final BookingStack undoStack;
    private final BookingQueue bookingQueue;
    private final RouteService routeService;
    private final UserService userService;

    public BookingService(RouteService routeService, UserService userService) {
        this.routeService = routeService;
        this.userService = userService;
        this.bookingMap = new HashMap<>(64);
        this.userHistory = new HashMap<>(32);
        this.waitlists = new HashMap<>(32);
        this.undoStack = new BookingStack(50);
        this.bookingQueue = new BookingQueue();
    }

    /** Book a ticket. */
    public void bookTicket(Scanner sc) {
        System.out.print("  Enter User ID: ");
        String userId = sc.nextLine().trim();
        User user = userService.getUser(userId);
        if (user == null) { System.out.println("  [ERROR] User not found."); return; }

        System.out.print("  Enter Route Code: ");
        String routeCode = sc.nextLine().trim().toUpperCase();
        Route route = routeService.getRoute(routeCode);
        if (route == null) { System.out.println("  [ERROR] Route not found."); return; }

        SeatArray seatArray = routeService.getSeatArray(routeCode);
        int seat = seatArray.getFirstAvailableSeat();
        if (seat == -1) {
            System.out.println("  [INFO] No seats available. Adding to waitlist.");
            addToWaitlistInternal(routeCode, userId);
            return;
        }

        System.out.print("  Preferred seat (1-" + route.getTotalSeats() + ") or 0 for auto: ");
        int preferred = Integer.parseInt(sc.nextLine().trim());
        if (preferred == 0) {
            preferred = seat;
        }
        if (!seatArray.bookSeat(preferred)) {
            System.out.println("  [INFO] Seat not available. Auto-assigning seat " + seat);
            if (!seatArray.bookSeat(seat)) return;
            preferred = seat;
        }

        String bookingId = IDGenerator.nextBookingId();
        Booking booking = new Booking(bookingId, userId, routeCode, preferred,
                "CONFIRMED", System.currentTimeMillis(), route.getPrice());
        bookingMap.put(bookingId, booking);

        // Add to user history
        if (!userHistory.containsKey(userId)) {
            userHistory.put(userId, new SinglyLinkedList<>());
        }
        userHistory.get(userId).addLast(booking);

        // Push to undo stack
        undoStack.push(booking, "BOOK");

        // Add to processing queue
        bookingQueue.enqueue(booking);

        System.out.println("  [SUCCESS] Booking confirmed! " + booking);
    }

    /** Cancel a booking. */
    public void cancelBooking(Scanner sc) {
        System.out.print("  Enter Booking ID: ");
        String bookingId = sc.nextLine().trim();
        Booking booking = bookingMap.get(bookingId);
        if (booking == null) { System.out.println("  [ERROR] Booking not found."); return; }
        if (booking.getStatus().equals("CANCELLED")) {
            System.out.println("  [ERROR] Booking is already cancelled.");
            return;
        }

        booking.setStatus("CANCELLED");
        SeatArray seatArray = routeService.getSeatArray(booking.getRouteCode());
        if (seatArray != null) {
            seatArray.cancelSeat(booking.getSeatNumber());
        }

        // Push to undo stack
        undoStack.push(booking, "CANCEL");

        System.out.println("  [SUCCESS] Booking " + bookingId + " cancelled. Seat " + booking.getSeatNumber() + " freed.");

        // Auto-promote from waitlist
        DoublyLinkedList<String> wl = waitlists.get(booking.getRouteCode());
        if (wl != null && !wl.isEmpty()) {
            String nextUserId = wl.removeFirst();
            System.out.println("  [INFO] Promoting user " + nextUserId + " from waitlist...");
            autoBook(nextUserId, booking.getRouteCode());
        }
    }

    /** Undo the last booking action. */
    public void undoLastAction() {
        if (undoStack.isEmpty()) {
            System.out.println("  [INFO] Nothing to undo.");
            return;
        }
        String actionType = undoStack.peekActionType();
        Booking booking = undoStack.pop();

        if ("BOOK".equals(actionType)) {
            // Undo a booking → cancel it
            booking.setStatus("CANCELLED");
            SeatArray sa = routeService.getSeatArray(booking.getRouteCode());
            if (sa != null) sa.cancelSeat(booking.getSeatNumber());
            System.out.println("  [UNDO] Reversed booking: " + booking.getBookingId() + " → CANCELLED");
        } else if ("CANCEL".equals(actionType)) {
            // Undo a cancellation → re-confirm it
            SeatArray sa = routeService.getSeatArray(booking.getRouteCode());
            if (sa != null && sa.bookSeat(booking.getSeatNumber())) {
                booking.setStatus("CONFIRMED");
                System.out.println("  [UNDO] Reversed cancellation: " + booking.getBookingId() + " → CONFIRMED");
            } else {
                System.out.println("  [UNDO] Could not reverse cancellation (seat no longer available).");
            }
        }
    }

    /** View booking history for a user. */
    public void viewHistory(Scanner sc) {
        System.out.print("  Enter User ID: ");
        String userId = sc.nextLine().trim();
        SinglyLinkedList<Booking> history = userHistory.get(userId);
        if (history == null || history.isEmpty()) {
            System.out.println("  No booking history for user " + userId);
            return;
        }
        System.out.println("  Booking history for " + userId + ":");
        history.display();
    }

    /** View seat map for a route. */
    public void viewSeatMap(Scanner sc) {
        System.out.print("  Enter Route Code: ");
        String routeCode = sc.nextLine().trim().toUpperCase();
        SeatArray sa = routeService.getSeatArray(routeCode);
        if (sa == null) { System.out.println("  [ERROR] Route not found."); return; }
        sa.displaySeatMap();
    }

    // -------- Waitlist --------

    /** Add user to waitlist for a route (via console). */
    public void addToWaitlist(Scanner sc) {
        System.out.print("  Enter User ID: ");
        String userId = sc.nextLine().trim();
        if (userService.getUser(userId) == null) { System.out.println("  [ERROR] User not found."); return; }
        System.out.print("  Enter Route Code: ");
        String routeCode = sc.nextLine().trim().toUpperCase();
        if (routeService.getRoute(routeCode) == null) { System.out.println("  [ERROR] Route not found."); return; }
        addToWaitlistInternal(routeCode, userId);
    }

    private void addToWaitlistInternal(String routeCode, String userId) {
        if (!waitlists.containsKey(routeCode)) {
            waitlists.put(routeCode, new DoublyLinkedList<>());
        }
        waitlists.get(routeCode).addLast(userId);
        System.out.println("  [SUCCESS] User " + userId + " added to waitlist for " + routeCode);
    }

    /** View waitlist for a route. */
    public void viewWaitlist(Scanner sc) {
        System.out.print("  Enter Route Code: ");
        String routeCode = sc.nextLine().trim().toUpperCase();
        DoublyLinkedList<String> wl = waitlists.get(routeCode);
        if (wl == null || wl.isEmpty()) {
            System.out.println("  Waitlist for " + routeCode + " is empty.");
            return;
        }
        System.out.println("  Waitlist for " + routeCode + " (front → back):");
        wl.display();
        System.out.println("  (reverse):");
        wl.displayReverse();
    }

    // -------- Queue --------

    /** View booking processing queue. */
    public void viewQueue() { bookingQueue.display(); }

    /** Process next booking from queue. */
    public void processNext() {
        Booking b = bookingQueue.dequeue();
        if (b == null) { System.out.println("  [INFO] Booking queue is empty."); return; }
        System.out.println("  [PROCESSED] " + b);
    }

    // -------- Internal auto-book for waitlist promotion --------

    private void autoBook(String userId, String routeCode) {
        Route route = routeService.getRoute(routeCode);
        SeatArray sa = routeService.getSeatArray(routeCode);
        int seat = sa.getFirstAvailableSeat();
        if (seat == -1) {
            System.out.println("  [INFO] Still no seats for auto-promotion. Re-waitlisting.");
            addToWaitlistInternal(routeCode, userId);
            return;
        }
        sa.bookSeat(seat);
        String bookingId = IDGenerator.nextBookingId();
        Booking booking = new Booking(bookingId, userId, routeCode, seat,
                "CONFIRMED", System.currentTimeMillis(), route.getPrice());
        bookingMap.put(bookingId, booking);
        if (!userHistory.containsKey(userId)) {
            userHistory.put(userId, new SinglyLinkedList<>());
        }
        userHistory.get(userId).addLast(booking);
        System.out.println("  [AUTO-BOOKED] " + booking);
    }

    // -------- Accessors --------

    public Booking getBooking(String bookingId) { return bookingMap.get(bookingId); }
    public BookingStack getUndoStack() { return undoStack; }
}