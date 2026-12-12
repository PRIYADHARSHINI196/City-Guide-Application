package com.cityguide;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class RestaurantRepository {
    private final List<Restaurant> restaurants = new ArrayList<>();
    private int nextId = 1;

    public RestaurantRepository() {
        seedData();
    }

    public Restaurant add(String name, String location, String cuisine,
                          double costForTwo, double rating) {
        Restaurant r = new Restaurant(nextId++, name, location, cuisine, costForTwo, rating);
        restaurants.add(r);
        return r;
    }

    public List<Restaurant> findAll() {
        return new ArrayList<>(restaurants);
    }

    public Optional<Restaurant> findById(int id) {
        return restaurants.stream().filter(r -> r.getId() == id).findFirst();
    }

    public List<Restaurant> searchByCuisine(String cuisine) {
        return restaurants.stream()
                .filter(r -> r.getCuisine().equalsIgnoreCase(cuisine))
                .collect(Collectors.toList());
    }

    public List<Restaurant> searchByLocation(String location) {
        return restaurants.stream()
                .filter(r -> r.getLocation().toLowerCase().contains(location.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Restaurant> filterByMaxCost(double maxCost) {
        return restaurants.stream()
                .filter(r -> r.getAverageCostForTwo() <= maxCost)
                .collect(Collectors.toList());
    }

    public List<Restaurant> filterByMinRating(double minRating) {
        return restaurants.stream()
                .filter(r -> r.getRating() >= minRating)
                .collect(Collectors.toList());
    }

    public List<Restaurant> sortedByRating() {
        return restaurants.stream()
                .sorted(Comparator.comparingDouble(Restaurant::getRating).reversed())
                .collect(Collectors.toList());
    }

    private void seedData() {
        Restaurant a = add("Spice Garden", "Anna Nagar", "South Indian", 400, 4.5);
        a.addMenuItem("Masala Dosa", 90);
        a.addMenuItem("Filter Coffee", 40);
        a.addMenuItem("Meals (Unlimited)", 180);

        Restaurant b = add("Dragon Wok", "T Nagar", "Chinese", 700, 4.1);
        b.addMenuItem("Veg Manchurian", 160);
        b.addMenuItem("Hakka Noodles", 190);
        b.addMenuItem("Chilli Chicken", 240);

        Restaurant c = add("Biryani House", "Velachery", "Biryani", 600, 4.7);
        c.addMenuItem("Chicken Biryani", 220);
        c.addMenuItem("Mutton Biryani", 320);
        c.addMenuItem("Raita", 40);

        Restaurant d = add("Pizza Corner", "Adyar", "Italian", 900, 3.9);
        d.addMenuItem("Margherita Pizza", 280);
        d.addMenuItem("Pasta Alfredo", 260);
        d.addMenuItem("Garlic Bread", 120);
    }
}
