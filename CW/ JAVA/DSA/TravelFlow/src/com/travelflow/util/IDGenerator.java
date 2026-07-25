package com.travelflow.util;

/**
 * Generates unique sequential IDs for various entities.
 */
public class IDGenerator {

    private static int userCounter = 0;
    private static int bookingCounter = 0;
    private static int refundCounter = 0;
    private static int serviceCounter = 0;

    public static String nextUserId() {
        return "U" + String.format("%04d", ++userCounter);
    }

    public static String nextBookingId() {
        return "B" + String.format("%05d", ++bookingCounter);
    }

    public static String nextRefundId() {
        return "R" + String.format("%04d", ++refundCounter);
    }

    public static String nextServiceId() {
        return "S" + String.format("%04d", ++serviceCounter);
    }
}