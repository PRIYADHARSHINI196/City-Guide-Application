package com.cityguide;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final RestaurantRepository repo = new RestaurantRepository();
    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== City Guide: Restaurant Finder ===");
        boolean running = true;
        while (running) {
            printMenu();
            switch (readLine("Choose an option: ")) {
                case "1" -> print(repo.findAll());
                case "2" -> print(repo.searchByCuisine(readLine("Cuisine: ")));
                case "3" -> print(repo.searchByLocation(readLine("Location: ")));
                case "4" -> print(repo.filterByMaxCost(readDouble("Max cost for two: ")));
                case "5" -> print(repo.filterByMinRating(readDouble("Min rating (0-5): ")));
                case "6" -> print(repo.sortedByRating());
                case "7" -> showMenu();
                case "8" -> addRestaurant();
                case "0" -> running = false;
                default -> System.out.println("Invalid option, try again.");
            }
        }
        System.out.println("Goodbye!");
    }

    private static void printMenu() {
        System.out.println("""

                1. List all restaurants
                2. Search by cuisine
                3. Search by location
                4. Filter by max cost for two
                5. Filter by min rating
                6. Top rated first
                7. View a restaurant's menu
                8. Add a restaurant
                0. Exit""");
    }

    private static void print(List<Restaurant> list) {
        if (list.isEmpty()) {
            System.out.println("No restaurants found.");
            return;
        }
        list.forEach(System.out::println);
    }

    private static void showMenu() {
        int id = (int) readDouble("Restaurant ID: ");
        Optional<Restaurant> r = repo.findById(id);
        if (r.isEmpty()) {
            System.out.println("Restaurant not found.");
            return;
        }
        System.out.println("--- Menu: " + r.get().getName() + " ---");
        r.get().getMenu().forEach(System.out::println);
    }

    private static void addRestaurant() {
        String name = readLine("Name: ");
        String location = readLine("Location: ");
        String cuisine = readLine("Cuisine: ");
        double cost = readDouble("Average cost for two: ");
        double rating = readDouble("Rating (0-5): ");
        try {
            Restaurant r = repo.add(name, location, cuisine, cost, rating);
            r.setRating(rating);
            String more = readLine("Add menu items? (y/n): ");
            while (more.equalsIgnoreCase("y")) {
                r.addMenuItem(readLine("Item name: "), readDouble("Price: "));
                more = readLine("Add another? (y/n): ");
            }
            System.out.println("Added: " + r);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return in.nextLine().trim();
    }

    private static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
