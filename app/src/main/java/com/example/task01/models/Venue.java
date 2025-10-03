package com.example.task01.models;

/**
 * Venue model class for Wedding Venue Listings
 * Represents a wedding venue with details and pricing
 */
public class Venue {
    private int id;
    private String name;
    private String location;
    private int priceMin;
    private int priceMax;
    private int capacity;
    private int imageRes; // Resource ID for venue image
    private String description;
    private float rating;

    // Default constructor
    public Venue() {}

    // Constructor without ID (for new venues)
    public Venue(String name, String location, int priceMin, int priceMax, int capacity, int imageRes) {
        this.name = name;
        this.location = location;
        this.priceMin = priceMin;
        this.priceMax = priceMax;
        this.capacity = capacity;
        this.imageRes = imageRes;
        this.rating = 4.0f; // Default rating
    }

    // Constructor with all fields
    public Venue(int id, String name, String location, int priceMin, int priceMax, 
                 int capacity, int imageRes, String description, float rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.priceMin = priceMin;
        this.priceMax = priceMax;
        this.capacity = capacity;
        this.imageRes = imageRes;
        this.description = description;
        this.rating = rating;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getPriceMin() {
        return priceMin;
    }

    public void setPriceMin(int priceMin) {
        this.priceMin = priceMin;
    }

    public int getPriceMax() {
        return priceMax;
    }

    public void setPriceMax(int priceMax) {
        this.priceMax = priceMax;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getImageRes() {
        return imageRes;
    }

    public void setImageRes(int imageRes) {
        this.imageRes = imageRes;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Venue{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", priceMin=" + priceMin +
                ", priceMax=" + priceMax +
                ", capacity=" + capacity +
                ", rating=" + rating +
                '}';
    }
}
