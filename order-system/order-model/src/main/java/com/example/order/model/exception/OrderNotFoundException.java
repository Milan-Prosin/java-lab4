package com.example.order.model.exception;

public class OrderNotFoundException extends OrderException {

    public OrderNotFoundException(long id) {
        super("Замовлення з номером " + id + " не знайдено");
    }
}
