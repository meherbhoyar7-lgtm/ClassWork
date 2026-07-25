package com.travelflow.datastructures;

/**
 * Fixed-size boolean array representing a seat layout.
 * true  = seat is available
 * false = seat is booked
 *
 * DSA: Arrays (M3 – CO3)
 */
public class SeatArray {

    private boolean[] seats;
    private int totalSeats;
    private int bookedCount;

    /**
     * Initializes all seats as available.
     * @param totalSeats number of seats on the vehicle/transport
     */
    public SeatArray(int totalSeats) {
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats];
        this.bookedCount = 0;
        for (int i = 0; i < totalSeats; i++) {
            seats[i] = true; // all available initially
        }
    }

    /**
     * Books a specific seat (1-indexed for user convenience).
     * @param seatNumber seat to book (1 to totalSeats)
     * @return true if booking succeeded
     */
    public boolean bookSeat(int seatNumber) {
        int idx = seatNumber - 1;
        if (idx < 0 || idx >= totalSeats) {
            System.out.println("  [ERROR] Seat " + seatNumber + " is out of range (1-" + totalSeats + ").");
            return false;
        }
        if (!seats[idx]) {
            System.out.println("  [ERROR] Seat " + seatNumber + " is already booked.");
            return false;
        }
        seats[idx] = false;
        bookedCount++;
        return true;
    }

    /**
     * Cancels (frees) a specific seat.
     * @param seatNumber seat to cancel (1 to totalSeats)
     * @return true if cancellation succeeded
     */
    public boolean cancelSeat(int seatNumber) {
        int idx = seatNumber - 1;
        if (idx < 0 || idx >= totalSeats) {
            System.out.println("  [ERROR] Seat " + seatNumber + " is out of range (1-" + totalSeats + ").");
            return false;
        }
        if (seats[idx]) {
            System.out.println("  [ERROR] Seat " + seatNumber + " is not booked.");
            return false;
        }
        seats[idx] = true;
        bookedCount--;
        return true;
    }

    /**
     * Returns the first available seat number (1-indexed), or -1 if full.
     */
    public int getFirstAvailableSeat() {
        for (int i = 0; i < totalSeats; i++) {
            if (seats[i]) return i + 1;
        }
        return -1;
    }

    /**
     * Returns count of available seats.
     */
    public int getAvailableSeatsCount() {
        return totalSeats - bookedCount;
    }

    /**
     * Displays a visual seat map.
     */
    public void displaySeatMap() {
        System.out.println("  Seat Map  ( [O] = Available  [X] = Booked )");
        System.out.print("  ");
        for (int i = 0; i < totalSeats; i++) {
            System.out.printf("%3d:%s ", (i + 1), seats[i] ? "[O]" : "[X]");
            if ((i + 1) % 10 == 0) {
                System.out.println();
                System.out.print("  ");
            }
        }
        System.out.println();
        System.out.println("  Available: " + getAvailableSeatsCount() + " / " + totalSeats);
    }

    public int getTotalSeats() { return totalSeats; }
}