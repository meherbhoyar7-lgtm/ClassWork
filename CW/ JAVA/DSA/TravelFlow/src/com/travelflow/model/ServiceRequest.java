package com.travelflow.model;

/**
 * Represents a customer com.travelflow.service / support request.
 */
public class ServiceRequest {

    private String requestId;
    private String userId;
    private String description;
    private int priority; // higher number = higher priority

    public ServiceRequest(String requestId, String userId, String description, int priority) {
        this.requestId = requestId;
        this.userId = userId;
        this.description = description;
        this.priority = priority;
    }

    // -------- Getters & Setters --------

    public String getRequestId() { return requestId; }
    public void setRequestId(String requestId) { this.requestId = requestId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    @Override
    public String toString() {
        return String.format("| %-10s | %-8s | %-30s | Priority: %-2d |",
                requestId, userId, description, priority);
    }
}