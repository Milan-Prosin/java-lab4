package com.example.order.model;

public enum OrderStatus {
    NEW("нове"),
    PROCESSING("в обробці"),
    DONE("виконано"),
    FAILED("помилка");

    private final String title;

    OrderStatus(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
