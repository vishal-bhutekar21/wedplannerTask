package com.example.task01.utils;

/**
 * Constants class for Wedding Planner App
 * Contains shared preferences keys and other constant values
 */
public class Constants {
    
    // SharedPreferences
    public static final String PREFS_NAME = "WeddingPlannerPrefs";
    public static final String KEY_IS_LOGGED_IN = "isLoggedIn";
    public static final String KEY_USER_ID = "userId";
    public static final String KEY_USER_EMAIL = "userEmail";
    
    // Intent extras
    public static final String EXTRA_USER_ID = "extra_user_id";
    public static final String EXTRA_TASK_ID = "extra_task_id";
    public static final String EXTRA_VENUE_ID = "extra_venue_id";
    
    // Date formats
    public static final String DATE_FORMAT = "MMM dd, yyyy";
    public static final String DATE_TIME_FORMAT = "MMM dd, yyyy HH:mm";
    
    // Animation durations
    public static final int ANIMATION_DURATION_SHORT = 300;
    public static final int ANIMATION_DURATION_MEDIUM = 500;
    public static final int ANIMATION_DURATION_LONG = 800;
    
    // Filter constants
    public static final String FILTER_ALL = "all";
    public static final String FILTER_COMPLETED = "completed";
    public static final String FILTER_PENDING = "pending";
    
    // Capacity ranges for venue filtering
    public static final int CAPACITY_SMALL_MAX = 100;
    public static final int CAPACITY_MEDIUM_MAX = 300;
    public static final int CAPACITY_LARGE_MIN = 300;
    
    // Price ranges
    public static final int PRICE_BUDGET_MAX = 5000;
    public static final int PRICE_MODERATE_MAX = 10000;
    public static final int PRICE_LUXURY_MIN = 15000;
    
    // Request codes
    public static final int REQUEST_CODE_LOGIN = 1001;
    public static final int REQUEST_CODE_SIGNUP = 1002;
    public static final int REQUEST_CODE_ADD_TASK = 1003;
    public static final int REQUEST_CODE_EDIT_TASK = 1004;
    
    // Wedding theme colors (hex values)
    public static final String COLOR_PRIMARY = "#FFB6C1"; // Light Pink
    public static final String COLOR_SECONDARY = "#FFD700"; // Gold
    public static final String COLOR_BACKGROUND = "#FFFFF0"; // Ivory
    public static final String COLOR_ACCENT = "#FF69B4"; // Hot Pink
    
    private Constants() {
        // Private constructor to prevent instantiation
    }
}
