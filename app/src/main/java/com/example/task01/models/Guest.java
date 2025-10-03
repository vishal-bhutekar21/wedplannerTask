package com.example.task01.models;

/**
 * Guest model class for Wedding Guest List
 * Represents a wedding guest with RSVP status
 */
public class Guest {
    private int id;
    private String name;
    private String email;
    private RSVPStatus rsvpStatus;
    private int userId; // Foreign key to associate guest with user

    public enum RSVPStatus {
        PENDING, YES, MAYBE, NO
    }

    // Default constructor
    public Guest() {}

    // Constructor without ID (for new guests)
    public Guest(String name, String email, RSVPStatus rsvpStatus) {
        this.name = name;
        this.email = email;
        this.rsvpStatus = rsvpStatus;
    }

    // Constructor with all fields
    public Guest(int id, String name, String email, RSVPStatus rsvpStatus, int userId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.rsvpStatus = rsvpStatus;
        this.userId = userId;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public RSVPStatus getRsvpStatus() {
        return rsvpStatus;
    }

    public void setRsvpStatus(RSVPStatus rsvpStatus) {
        this.rsvpStatus = rsvpStatus;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Helper methods
    public String getInitials() {
        if (name == null || name.trim().isEmpty()) {
            return "?";
        }
        
        String[] nameParts = name.trim().split("\\s+");
        StringBuilder initials = new StringBuilder();
        
        for (int i = 0; i < Math.min(2, nameParts.length); i++) {
            if (!nameParts[i].isEmpty()) {
                initials.append(nameParts[i].charAt(0));
            }
        }
        
        return initials.toString().toUpperCase();
    }

    public String getRsvpStatusText() {
        switch (rsvpStatus) {
            case YES:
                return "Confirmed";
            case NO:
                return "Declined";
            case MAYBE:
                return "Maybe";
            case PENDING:
            default:
                return "Pending";
        }
    }

    public int getRsvpStatusColor() {
        switch (rsvpStatus) {
            case YES:
                return android.R.color.holo_green_dark;
            case NO:
                return android.R.color.holo_red_dark;
            case MAYBE:
                return android.R.color.holo_orange_dark;
            case PENDING:
            default:
                return android.R.color.darker_gray;
        }
    }

    @Override
    public String toString() {
        return "Guest{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", rsvpStatus=" + rsvpStatus +
                ", userId=" + userId +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        
        Guest guest = (Guest) obj;
        return id == guest.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
