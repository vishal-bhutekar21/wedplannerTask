package com.example.task01.models;

/**
 * TimelineEvent model for wedding day timeline planning
 * Represents individual events in the wedding day schedule
 */
public class TimelineEvent {
    private int id;
    private String time;
    private String title;
    private String description;
    private EventType eventType;
    private boolean isCompleted;
    private int duration; // in minutes
    private String location;
    private String notes;

    public enum EventType {
        PREPARATION("Preparation", "#9CAF88"),
        CEREMONY("Ceremony", "#F4C2C2"),
        RECEPTION("Reception", "#D4A5A5"),
        PHOTOGRAPHY("Photography", "#7BA05B"),
        CELEBRATION("Celebration", "#F7E7CE"),
        SETUP("Setup", "#BDC1C6"),
        CUSTOM("Custom", "#9AA0A6");

        private final String displayName;
        private final String color;

        EventType(String displayName, String color) {
            this.displayName = displayName;
            this.color = color;
        }

        public String getDisplayName() {
            return displayName;
        }

        public String getColor() {
            return color;
        }
    }

    // Constructors
    public TimelineEvent() {}

    public TimelineEvent(String time, String title, String description, EventType eventType) {
        this.time = time;
        this.title = title;
        this.description = description;
        this.eventType = eventType;
        this.isCompleted = false;
        this.duration = 60; // default 1 hour
    }

    public TimelineEvent(int id, String time, String title, String description, 
                        EventType eventType, boolean isCompleted, int duration, 
                        String location, String notes) {
        this.id = id;
        this.time = time;
        this.title = title;
        this.description = description;
        this.eventType = eventType;
        this.isCompleted = isCompleted;
        this.duration = duration;
        this.location = location;
        this.notes = notes;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    // Helper methods
    public String getFormattedDuration() {
        if (duration < 60) {
            return duration + " min";
        } else {
            int hours = duration / 60;
            int minutes = duration % 60;
            if (minutes == 0) {
                return hours + "h";
            } else {
                return hours + "h " + minutes + "m";
            }
        }
    }

    public String getEventIcon() {
        switch (eventType) {
            case PREPARATION:
                return "💄";
            case CEREMONY:
                return "💒";
            case RECEPTION:
                return "🍽️";
            case PHOTOGRAPHY:
                return "📸";
            case CELEBRATION:
                return "🎉";
            case SETUP:
                return "🔧";
            case CUSTOM:
            default:
                return "📅";
        }
    }

    @Override
    public String toString() {
        return "TimelineEvent{" +
                "id=" + id +
                ", time='" + time + '\'' +
                ", title='" + title + '\'' +
                ", eventType=" + eventType +
                ", isCompleted=" + isCompleted +
                '}';
    }
}
