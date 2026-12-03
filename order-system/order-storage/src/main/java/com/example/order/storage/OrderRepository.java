package com.example.order.storage;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderNotFoundException;

import java.util.List;
import java.util.function.Predicate;

public interface OrderRepository<T extends Product> {

    void save(Order<? extends T> order);

    Order<? extends T> findById(long id) throws OrderNotFoundException;

    List<Order<? extends T>> findAll();

    List<Order<? extends T>> find(Predicate<? super Order<? extends T>> filter);

    int count();
}
