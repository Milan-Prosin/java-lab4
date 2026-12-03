package com.example.order.model;

import lombok.Builder;
import lombok.Getter;

@Getter
public class Electronics extends Product {

    private final String brand;
    private final int warrantyMonths;

    @Builder
    public Electronics(String name, double price, String brand, int warrantyMonths) {
        super(name, price);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public String getCategory() {
        return "Електроніка";
    }

    @Override
    public String toString() {
        return String.format("%s (%s), %.2f грн, гарантія %d міс.", getName(), brand, getPrice(), warrantyMonths);
    }
}
