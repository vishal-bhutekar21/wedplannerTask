package com.example.task01.models;

/**
 * User model class for Wedding Planner App
 * Represents a user with email, mobile, and password
 */
public class User {
    private int id;
    private String email;
    private String mobile;
    private String password;

    // Default constructor
    public User() {}

    // Constructor without ID (for new users)
    public User(String email, String mobile, String password) {
        this.email = email;
        this.mobile = mobile;
        this.password = password;
    }

    // Constructor with ID (for existing users)
    public User(int id, String email, String mobile, String password) {
        this.id = id;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                '}';
    }
}
