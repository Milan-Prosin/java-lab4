package com.example.order.storage.internal;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderNotFoundException;
import com.example.order.storage.OrderRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

public class InMemoryOrderRepository<T extends Product> implements OrderRepository<T> {

    private final Map<Long, Order<? extends T>> orders = new LinkedHashMap<>();

    @Override
    public synchronized void save(Order<? extends T> order) {
        orders.put(order.getId(), order);
    }

    @Override
    public synchronized Order<? extends T> findById(long id) throws OrderNotFoundException {
        Order<? extends T> order = orders.get(id);
        if (order == null) {
            throw new OrderNotFoundException(id);
        }
        return order;
    }

    @Override
    public synchronized List<Order<? extends T>> findAll() {
        return new ArrayList<>(orders.values());
    }

    @Override
    public synchronized List<Order<? extends T>> find(Predicate<? super Order<? extends T>> filter) {
        List<Order<? extends T>> result = new ArrayList<>();
        for (Order<? extends T> order : orders.values()) {
            if (filter.test(order)) {
                result.add(order);
            }
        }
        return result;
    }

    @Override
    public synchronized int count() {
        return orders.size();
    }
}
