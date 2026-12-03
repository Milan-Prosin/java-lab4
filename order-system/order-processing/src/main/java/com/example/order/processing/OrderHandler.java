package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderException;

@FunctionalInterface
public interface OrderHandler<T extends Product> {

    void handle(Order<T> order) throws OrderException;
}
