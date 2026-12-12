package com.cityguide;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private final int id;
    private final String name;
    private final String location;
    private final String cuisine;
    private final double averageCostForTwo;
    private double rating;
    private final List<MenuItem> menu = new ArrayList<>();

    public Restaurant(int id, String name, String location, String cuisine,
                      double averageCostForTwo, double rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.cuisine = cuisine;
        this.averageCostForTwo = averageCostForTwo;
        this.rating = rating;
    }

    public void addMenuItem(String itemName, double price) {
        menu.add(new MenuItem(itemName, price));
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getCuisine() { return cuisine; }
    public double getAverageCostForTwo() { return averageCostForTwo; }
    public double getRating() { return rating; }
    public List<MenuItem> getMenu() { return menu; }

    public void setRating(double rating) {
        if (rating < 0 || rating > 5) {
            throw new IllegalArgumentException("Rating must be between 0 and 5");
        }
        this.rating = rating;
    }

    @Override
    public String toString() {
        return String.format("[%d] %-20s | %-12s | %-15s | Rs. %-6.0f for two | %.1f*",
                id, name, cuisine, location, averageCostForTwo, rating);
    }
}
