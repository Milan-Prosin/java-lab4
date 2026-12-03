package com.example.order.model;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Clothing extends Product {

    private final Size size;
    private final String material;
    private final String color;

    @Builder
    public Clothing(String name, double price, Size size, String material, String color) {
        super(name, price);
        this.size = size;
        this.material = material;
        this.color = color;
    }

    @Override
    public String getCategory() {
        return "Одяг";
    }

    @Override
    public String toString() {
        return String.format("%s, розмір %s, %s, %s, %.2f грн", getName(), size, material, color, getPrice());
    }
}
