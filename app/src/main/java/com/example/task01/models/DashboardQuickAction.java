package com.example.task01.models;

/**
 * DashboardQuickAction model for dashboard quick action items
 * Represents clickable action cards on the main dashboard
 */
public class DashboardQuickAction {
    private String title;
    private String icon;
    private String description;
    private ActionType actionType;
    private boolean isEnabled;
    private int notificationCount;

    public enum ActionType {
        ADD_TASK,
        BROWSE_VENUES,
        MANAGE_BUDGET,
        GUEST_LIST,
        TIMELINE,
        VENDORS,
        GALLERY,
        WEATHER,
        SEATING_CHART,
        REGISTRY,
        COUNTDOWN,
        NOTES
    }

    // Constructors
    public DashboardQuickAction() {
        this.isEnabled = true;
        this.notificationCount = 0;
    }

    public DashboardQuickAction(String title, String icon, String description, ActionType actionType) {
        this.title = title;
        this.icon = icon;
        this.description = description;
        this.actionType = actionType;
        this.isEnabled = true;
        this.notificationCount = 0;
    }

    public DashboardQuickAction(String title, String icon, String description, ActionType actionType, 
                               boolean isEnabled, int notificationCount) {
        this.title = title;
        this.icon = icon;
        this.description = description;
        this.actionType = actionType;
        this.isEnabled = isEnabled;
        this.notificationCount = notificationCount;
    }

    // Getters and Setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ActionType getActionType() {
        return actionType;
    }

    public void setActionType(ActionType actionType) {
        this.actionType = actionType;
    }

    public boolean isEnabled() {
        return isEnabled;
    }

    public void setEnabled(boolean enabled) {
        isEnabled = enabled;
    }

    public int getNotificationCount() {
        return notificationCount;
    }

    public void setNotificationCount(int notificationCount) {
        this.notificationCount = notificationCount;
    }

    // Helper methods
    public boolean hasNotifications() {
        return notificationCount > 0;
    }

    public String getFormattedNotificationCount() {
        if (notificationCount > 99) {
            return "99+";
        } else if (notificationCount > 0) {
            return String.valueOf(notificationCount);
        }
        return "";
    }

    public String getActionColor() {
        switch (actionType) {
            case ADD_TASK:
                return "#9CAF88"; // Sage green
            case BROWSE_VENUES:
                return "#F4C2C2"; // Dusty rose
            case MANAGE_BUDGET:
                return "#D4A5A5"; // Accent
            case GUEST_LIST:
                return "#7BA05B"; // Eucalyptus
            case TIMELINE:
                return "#F7E7CE"; // Champagne
            case VENDORS:
                return "#BDC1C6"; // Secondary
            case GALLERY:
                return "#9AA0A6"; // Hint
            case WEATHER:
                return "#34A853"; // Success
            default:
                return "#9CAF88"; // Default sage green
        }
    }

    @Override
    public String toString() {
        return "DashboardQuickAction{" +
                "title='" + title + '\'' +
                ", actionType=" + actionType +
                ", isEnabled=" + isEnabled +
                ", notificationCount=" + notificationCount +
                '}';
    }
}
