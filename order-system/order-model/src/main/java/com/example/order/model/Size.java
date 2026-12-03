package com.example.order.model;

public enum Size {
    XS(34), S(36), M(38), L(40), XL(42);

    private final int euroSize;

    Size(int euroSize) {
        this.euroSize = euroSize;
    }

    public int getEuroSize() {
        return euroSize;
    }
}
