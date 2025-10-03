package com.example.task01.utils;

import android.util.Patterns;
import java.util.regex.Pattern;

/**
 * Validator utility class for Wedding Planner App
 * Contains validation methods for user input
 */
public class Validator {
    
    // Email validation pattern
    private static final Pattern EMAIL_PATTERN = Patterns.EMAIL_ADDRESS;
    
    // Mobile number validation pattern (10 digits)
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^\\d{10}$");
    
    // Password validation pattern (minimum 6 characters)
    private static final Pattern PASSWORD_PATTERN = Pattern.compile("^.{6,}$");
    
    /**
     * Validates email address
     * @param email Email to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        return email != null && !email.trim().isEmpty() && EMAIL_PATTERN.matcher(email).matches();
    }
    
    /**
     * Validates mobile number
     * @param mobile Mobile number to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidMobile(String mobile) {
        return mobile != null && !mobile.trim().isEmpty() && MOBILE_PATTERN.matcher(mobile).matches();
    }
    
    /**
     * Validates password
     * @param password Password to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidPassword(String password) {
        return password != null && PASSWORD_PATTERN.matcher(password).matches();
    }
    
    /**
     * Validates if string is not empty
     * @param text Text to validate
     * @return true if not empty, false otherwise
     */
    public static boolean isNotEmpty(String text) {
        return text != null && !text.trim().isEmpty();
    }
    
    /**
     * Validates email or mobile number
     * @param identifier Email or mobile to validate
     * @return true if valid email or mobile, false otherwise
     */
    public static boolean isValidEmailOrMobile(String identifier) {
        return isValidEmail(identifier) || isValidMobile(identifier);
    }
    
    /**
     * Gets validation error message for email
     * @param email Email to validate
     * @return Error message or null if valid
     */
    public static String getEmailError(String email) {
        if (email == null || email.trim().isEmpty()) {
            return "Email is required";
        }
        if (!isValidEmail(email)) {
            return "Please enter a valid email address";
        }
        return null;
    }
    
    /**
     * Gets validation error message for mobile
     * @param mobile Mobile to validate
     * @return Error message or null if valid
     */
    public static String getMobileError(String mobile) {
        if (mobile == null || mobile.trim().isEmpty()) {
            return "Mobile number is required";
        }
        if (!isValidMobile(mobile)) {
            return "Please enter a valid 10-digit mobile number";
        }
        return null;
    }
    
    /**
     * Gets validation error message for password
     * @param password Password to validate
     * @return Error message or null if valid
     */
    public static String getPasswordError(String password) {
        if (password == null || password.trim().isEmpty()) {
            return "Password is required";
        }
        if (!isValidPassword(password)) {
            return "Password must be at least 6 characters long";
        }
        return null;
    }
    
    /**
     * Gets validation error message for email or mobile
     * @param identifier Email or mobile to validate
     * @return Error message or null if valid
     */
    public static String getIdentifierError(String identifier) {
        if (identifier == null || identifier.trim().isEmpty()) {
            return "Email or mobile number is required";
        }
        if (!isValidEmailOrMobile(identifier)) {
            return "Please enter a valid email or 10-digit mobile number";
        }
        return null;
    }
    
    private Validator() {
        // Private constructor to prevent instantiation
    }
}
