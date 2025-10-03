package com.example.task01.models;

/**
 * Task model class for Wedding Checklist
 * Represents a wedding planning task with details and completion status
 */
public class Task {
    private int id;
    private String title;
    private String description;
    private long dueDate; // Using timestamp
    private boolean isCompleted;
    private int userId; // Foreign key to associate task with user

    // Default constructor
    public Task() {}

    // Constructor without ID (for new tasks)
    public Task(String title, String description, long dueDate, boolean isCompleted, int userId) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.isCompleted = isCompleted;
        this.userId = userId;
    }

    // Constructor with ID (for existing tasks)
    public Task(int id, String title, String description, long dueDate, boolean isCompleted, int userId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.isCompleted = isCompleted;
        this.userId = userId;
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

    public long getDueDate() {
        return dueDate;
    }

    public void setDueDate(long dueDate) {
        this.dueDate = dueDate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "Task{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", dueDate=" + dueDate +
                ", isCompleted=" + isCompleted +
                ", userId=" + userId +
                '}';
    }
}
