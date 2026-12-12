package com.cityguide;

public record MenuItem(String name, double price) {
    @Override
    public String toString() {
        return String.format("%-25s Rs. %.2f", name, price);
    }
}
