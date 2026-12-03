package com.example.order.processing.internal;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderValidationException;

public class OrderValidator {

    public void validate(Order<? extends Product> order) throws OrderValidationException {
        if (order.getQuantity() <= 0) {
            throw new OrderValidationException("Замовлення #" + order.getId() + ": кількість має бути більшою за нуль");
        }
        Product product = order.getProduct();
        if (product == null) {
            throw new OrderValidationException("Замовлення #" + order.getId() + ": товар не вказано");
        }
        if (product.getPrice() <= 0) {
            throw new OrderValidationException("Замовлення #" + order.getId() + ": некоректна ціна " + product.getPrice());
        }
    }
}
