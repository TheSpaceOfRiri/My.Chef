package com.example.mychef;

/**
 * Ingredient model — holds all pantry item data
 */
public class Ingredient {
    private int id;
    private String name;
    private String quantity;
    private String expiryDate;   // stored as "YYYY-MM-DD"
    private String category;
    private int daysUntilExpiry; // computed field

    public Ingredient() {}

    public Ingredient(String name, String quantity, String expiryDate, String category) {
        this.name = name;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
        this.category = category;
    }

    // Expiry status: 0 = safe (green), 1 = warning (yellow), 2 = danger (red)
    public int getExpiryStatus() {
        if (daysUntilExpiry > 5) return 0;
        if (daysUntilExpiry > 2) return 1;
        return 2;
    }

    public String getExpiryStatusEmoji() {
        switch (getExpiryStatus()) {
            case 0: return "🟢";
            case 1: return "🟡";
            default: return "🔴";
        }
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getQuantity() { return quantity; }
    public void setQuantity(String quantity) { this.quantity = quantity; }
    public String getExpiryDate() { return expiryDate; }
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getDaysUntilExpiry() { return daysUntilExpiry; }
    public void setDaysUntilExpiry(int days) { this.daysUntilExpiry = days; }
}
