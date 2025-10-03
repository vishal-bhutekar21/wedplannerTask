package com.example.task01.models;

/**
 * Vendor model for wedding service providers
 * Represents photographers, caterers, florists, musicians, and other wedding vendors
 */
public class Vendor {
    private int id;
    private String name;
    private String icon;
    private String description;
    private VendorCategory category;
    private String price;
    private String email;
    private String phone;
    private float rating;
    private String specialties;
    private VendorStatus status;
    private String website;
    private String address;
    private String notes;
    private boolean isFavorite;

    public enum VendorCategory {
        ALL("All", "🏷️"),
        PHOTOGRAPHER("Photographer", "📸"),
        CATERER("Caterer", "🍽️"),
        FLORIST("Florist", "🌸"),
        MUSICIAN("Musician", "🎵"),
        DECORATOR("Decorator", "✨"),
        VIDEOGRAPHER("Videographer", "🎥"),
        DJ("DJ", "🎧"),
        BAKER("Baker", "🎂"),
        TRANSPORTATION("Transportation", "🚗"),
        OFFICIANT("Officiant", "👨‍💼"),
        MAKEUP_ARTIST("Makeup Artist", "💄"),
        HAIR_STYLIST("Hair Stylist", "💇‍♀️"),
        OTHER("Other", "🔧");

        private final String displayName;
        private final String icon;

        VendorCategory(String displayName, String icon) {
            this.displayName = displayName;
            this.icon = icon;
        }

        public String getDisplayName() {
            return displayName;
        }

        public String getIcon() {
            return icon;
        }
    }

    public enum VendorStatus {
        PENDING("Pending", "#9AA0A6"),
        CONTACTED("Contacted", "#FBBC04"),
        QUOTE_REQUESTED("Quote Requested", "#4285F4"),
        QUOTE_RECEIVED("Quote Received", "#9CAF88"),
        BOOKED("Booked", "#34A853"),
        DECLINED("Declined", "#EA4335"),
        BACKUP("Backup Option", "#BDC1C6");

        private final String displayName;
        private final String color;

        VendorStatus(String displayName, String color) {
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
    public Vendor() {
        this.rating = 0.0f;
        this.status = VendorStatus.PENDING;
        this.isFavorite = false;
    }

    public Vendor(String name, String icon, String description, VendorCategory category, 
                  String price, String email, String phone, float rating, String specialties, VendorStatus status) {
        this.name = name;
        this.icon = icon;
        this.description = description;
        this.category = category;
        this.price = price;
        this.email = email;
        this.phone = phone;
        this.rating = rating;
        this.specialties = specialties;
        this.status = status;
        this.isFavorite = false;
    }

    // Full constructor
    public Vendor(int id, String name, String icon, String description, VendorCategory category, 
                  String price, String email, String phone, float rating, String specialties, 
                  VendorStatus status, String website, String address, String notes, boolean isFavorite) {
        this.id = id;
        this.name = name;
        this.icon = icon;
        this.description = description;
        this.category = category;
        this.price = price;
        this.email = email;
        this.phone = phone;
        this.rating = rating;
        this.specialties = specialties;
        this.status = status;
        this.website = website;
        this.address = address;
        this.notes = notes;
        this.isFavorite = isFavorite;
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

    public VendorCategory getCategory() {
        return category;
    }

    public void setCategory(VendorCategory category) {
        this.category = category;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public String getSpecialties() {
        return specialties;
    }

    public void setSpecialties(String specialties) {
        this.specialties = specialties;
    }

    public VendorStatus getStatus() {
        return status;
    }

    public void setStatus(VendorStatus status) {
        this.status = status;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    // Helper methods
    public String getFormattedRating() {
        return String.format("%.1f", rating);
    }

    public boolean isBooked() {
        return status == VendorStatus.BOOKED;
    }

    public boolean isContacted() {
        return status == VendorStatus.CONTACTED || 
               status == VendorStatus.QUOTE_REQUESTED || 
               status == VendorStatus.QUOTE_RECEIVED;
    }

    public String getStatusColor() {
        return status.getColor();
    }

    public String getCategoryIcon() {
        return category.getIcon();
    }

    @Override
    public String toString() {
        return "Vendor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", category=" + category +
                ", price='" + price + '\'' +
                ", rating=" + rating +
                ", status=" + status +
                ", isFavorite=" + isFavorite +
                '}';
    }
}
