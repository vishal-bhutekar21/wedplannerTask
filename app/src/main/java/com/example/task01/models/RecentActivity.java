package com.example.task01.models;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * RecentActivity model for tracking user activities in the wedding planner
 * Shows recent actions taken by the user for quick reference
 */
public class RecentActivity {
    private int id;
    private String title;
    private String description;
    private String timeAgo;
    private String icon;
    private ActivityType activityType;
    private Date timestamp;
    private boolean isImportant;

    public enum ActivityType {
        TASK_COMPLETED("Task Completed", "#34A853"),
        TASK_ADDED("Task Added", "#9CAF88"),
        GUEST_ADDED("Guest Added", "#F4C2C2"),
        GUEST_RSVP("Guest RSVP", "#7BA05B"),
        BUDGET_UPDATED("Budget Updated", "#D4A5A5"),
        VENUE_VISITED("Venue Visited", "#F7E7CE"),
        VENDOR_CONTACTED("Vendor Contacted", "#BDC1C6"),
        TIMELINE_UPDATED("Timeline Updated", "#9AA0A6"),
        PHOTO_ADDED("Photo Added", "#FBBC04"),
        NOTE_CREATED("Note Created", "#4285F4");

        private final String displayName;
        private final String color;

        ActivityType(String displayName, String color) {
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
    public RecentActivity() {
        this.timestamp = new Date();
        this.isImportant = false;
    }

    public RecentActivity(String title, String description, String timeAgo, String icon) {
        this.title = title;
        this.description = description;
        this.timeAgo = timeAgo;
        this.icon = icon;
        this.timestamp = new Date();
        this.isImportant = false;
        this.activityType = determineActivityType(title);
    }

    public RecentActivity(int id, String title, String description, String timeAgo, String icon, 
                         ActivityType activityType, Date timestamp, boolean isImportant) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.timeAgo = timeAgo;
        this.icon = icon;
        this.activityType = activityType;
        this.timestamp = timestamp;
        this.isImportant = isImportant;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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

    public String getTimeAgo() {
        return timeAgo;
    }

    public void setTimeAgo(String timeAgo) {
        this.timeAgo = timeAgo;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Date timestamp) {
        this.timestamp = timestamp;
    }

    public boolean isImportant() {
        return isImportant;
    }

    public void setImportant(boolean important) {
        isImportant = important;
    }

    // Helper methods
    private ActivityType determineActivityType(String title) {
        if (title.toLowerCase().contains("task completed")) {
            return ActivityType.TASK_COMPLETED;
        } else if (title.toLowerCase().contains("guest added")) {
            return ActivityType.GUEST_ADDED;
        } else if (title.toLowerCase().contains("budget")) {
            return ActivityType.BUDGET_UPDATED;
        } else if (title.toLowerCase().contains("venue")) {
            return ActivityType.VENUE_VISITED;
        } else if (title.toLowerCase().contains("timeline")) {
            return ActivityType.TIMELINE_UPDATED;
        } else if (title.toLowerCase().contains("vendor")) {
            return ActivityType.VENDOR_CONTACTED;
        } else if (title.toLowerCase().contains("photo")) {
            return ActivityType.PHOTO_ADDED;
        } else if (title.toLowerCase().contains("rsvp")) {
            return ActivityType.GUEST_RSVP;
        } else {
            return ActivityType.NOTE_CREATED;
        }
    }

    public String getFormattedTimestamp() {
        SimpleDateFormat format = new SimpleDateFormat("MMM dd, yyyy 'at' hh:mm a", Locale.getDefault());
        return format.format(timestamp);
    }

    public String getActivityColor() {
        return activityType != null ? activityType.getColor() : "#9CAF88";
    }

    public boolean isRecent() {
        long currentTime = System.currentTimeMillis();
        long activityTime = timestamp.getTime();
        long diffInHours = (currentTime - activityTime) / (1000 * 60 * 60);
        return diffInHours <= 24; // Consider recent if within 24 hours
    }

    @Override
    public String toString() {
        return "RecentActivity{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", timeAgo='" + timeAgo + '\'' +
                ", activityType=" + activityType +
                ", isImportant=" + isImportant +
                '}';
    }
}
