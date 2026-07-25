package com.travelflow.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * WaitlistEntry Model for tracking passengers waiting for seats
 */
public class WaitlistEntry {
    private String entryId;
    private String userId;
    private String passengerName;
    private String routeId;
    private LocalDateTime joinTime;
    private int priority; // 1=Premium, 2=Regular
    private String status; // WAITING, OFFERED, CANCELLED

    public WaitlistEntry(String entryId, String userId, String passengerName,
                        String routeId, int priority) {
        this.entryId = entryId;
        this.userId = userId;
        this.passengerName = passengerName;
        this.routeId = routeId;
        this.priority = priority;
        this.joinTime = LocalDateTime.now();
        this.status = "WAITING";
    }

    // Getters
    public String getEntryId() { return entryId; }
    public String getUserId() { return userId; }
    public String getPassengerName() { return passengerName; }
    public String getRouteId() { return routeId; }
    public LocalDateTime getJoinTime() { return joinTime; }
    public int getPriority() { return priority; }
    public String getStatus() { return status; }

    // Setters
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String priorityStr = (priority == 1) ? "PREMIUM" : "REGULAR";
        return String.format(
            "Entry: %s | User: %s | Passenger: %s | Route: %s | Priority: %s | Status: %s | Time: %s",
            entryId, userId, passengerName, routeId, priorityStr, status,
            joinTime.format(formatter)
        );
    }
}
