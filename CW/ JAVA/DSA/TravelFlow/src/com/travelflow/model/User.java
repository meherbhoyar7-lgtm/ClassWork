package com.travelflow.model;

/**
 * Represents a registered user on the TravelFlow platform.
 */
public class User {

    private String userId;
    private String name;
    private String email;
    private String phone;
    private String membershipTier; // STANDARD, SILVER, GOLD, PLATINUM

    public User(String userId, String name, String email, String phone, String membershipTier) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.membershipTier = membershipTier;
    }

    // -------- Getters & Setters --------

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getMembershipTier() { return membershipTier; }
    public void setMembershipTier(String membershipTier) { this.membershipTier = membershipTier; }

    @Override
    public String toString() {
        return String.format("| %-8s | %-18s | %-22s | %-12s | %-10s |",
                userId, name, email, phone, membershipTier);
    }
}