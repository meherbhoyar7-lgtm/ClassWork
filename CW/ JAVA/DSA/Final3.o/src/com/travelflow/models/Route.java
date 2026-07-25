package com.travelflow.models;

public class Route {

    private String id;
    private String type;          // Train / Flight / Bus
    private String source;
    private String destination;
    private String departure;
    private String arrival;
    private Seat[] seats;

    public Route(String id,String type,String source,String destination,
                 String departure,String arrival,Seat[] seats){

        this.id=id;
        this.type=type;
        this.source=source;
        this.destination=destination;
        this.departure=departure;
        this.arrival=arrival;
        this.seats=seats;
    }

    // ---------- BASIC GETTERS ----------

    public String getId(){ return id; }
    public String getType(){ return type; }
    public String getSource(){ return source; }
    public String getDestination(){ return destination; }
    public String getDeparture(){ return departure; }
    public String getArrival(){ return arrival; }

    public int getTotalSeats(){
        return seats.length;
    }

    // ---------- SEAT FETCH ----------

    public Seat getSeat(int index){

        if(index < 0 || index >= seats.length){
            System.out.println("Invalid Seat Index!");
            return null;
        }

        return seats[index];
    }

    // ---------- BOOK SEAT ----------

    public boolean bookSeat(int index){

        Seat s = getSeat(index);

        if(s == null) return false;

        if(s.isBooked()){
            System.out.println("Seat Already Booked!");
            return false;
        }

        s.book();
        return true;
    }

    // ---------- CANCEL SEAT ----------

    public void cancelSeat(int index){

        Seat s = getSeat(index);

        if(s != null)
            s.cancel();
    }

    // ---------- REALISTIC SEAT DISPLAY ----------

    public void showAvailableSeats(){

        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║    🪑 Available Seats 🪑           ║");
        System.out.println("╚════════════════════════════════════╝");

        String lastCoach = "";

        for(int i=0;i<seats.length;i++){

            if(!seats[i].isBooked()){

                String coach = seats[i].getCoach();

                if(!coach.equals(lastCoach)){
                    System.out.println("\n  --- " + coach + " ---");
                    lastCoach = coach;
                }

                System.out.println(
                        "  [" + String.format("%2d", i) + "] → " +
                                seats[i].fullInfo()
                );
            }
        }
    }

    // ---------- ROUTE SUMMARY ----------

    public void printRouteCard(){

        System.out.println(
                id + " | " +
                        type + " | " +
                        source + " → " + destination +
                        " | " + departure + " - " + arrival
        );
    }
}