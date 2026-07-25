package com.travelflow.models;

public class Booking {

    private String bookingId;
    private String userId;
    private String passengerName;
    private Route route;
    private Seat seat;

    public Booking(String bookingId,String userId,String passengerName,
                   Route route,Seat seat){

        this.bookingId=bookingId;
        this.userId=userId;
        this.passengerName=passengerName;
        this.route=route;
        this.seat=seat;
    }

    public String getUserId() {
        return userId ;
    }

    public String getBookingId(){
        return bookingId;
    }

    public String getRouteId(){
        return route.getId();
    }

    public String getPassengerName(){
        return passengerName;
    }

    public Seat getSeat(){
        return seat;
    }

    public String getSeatInfo(){
        return seat.fullInfo();
    }

    public void printTicket(){

        System.out.println("\n╔═══════════════════════════════════════╗");
        System.out.println("║           🎫 TICKET 🎫              ║");
        System.out.println("╠═══════════════════════════════════════╣");
        System.out.println("║ Passenger : " + padRight(passengerName, 23) + " ║");
        System.out.println("║ BookingID : " + padRight(bookingId, 23) + " ║");
        System.out.println("║ Vehicle   : " + padRight(route.getType(), 23) + " ║");
        System.out.println("║ Route     : " + padRight(route.getSource() + " → " + route.getDestination(), 23) + " ║");
        System.out.println("║ Seat      : " + padRight(seat.fullInfo(), 23) + " ║");
        System.out.println("║ Time      : " + padRight(route.getDeparture() + " - " + route.getArrival(), 23) + " ║");
        System.out.println("╚═══════════════════════════════════════╝");
    }

    private static String padRight(String text, int length) {
        return String.format("%-" + length + "s", text);
    }


}