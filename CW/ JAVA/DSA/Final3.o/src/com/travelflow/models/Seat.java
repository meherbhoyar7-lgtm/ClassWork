package com.travelflow.models;

public class Seat {

    private String coach;
    private String number;
    private String berthType;
    private String travelClass;
    private boolean booked;

    public Seat(String coach, String number, String berthType, String travelClass) {
        this.coach = coach;
        this.number = number;
        this.berthType = berthType;
        this.travelClass = travelClass;
        this.booked = false;
    }

    public boolean isBooked() {
        return booked;
    }

    public void book() {
        booked = true;
    }

    public void cancel() {
        booked = false;
    }

    public String fullInfo() {
        return coach + "-" + number + " (" + berthType + ", " + travelClass + ")";
    }

    // ⭐ REQUIRED GETTERS

    public String getCoach() {
        return coach;
    }

    public String getNumber() {
        return number;
    }

    public String getBerthType() {
        return berthType;
    }

    public String getTravelClass() {
        return travelClass;
    }
}