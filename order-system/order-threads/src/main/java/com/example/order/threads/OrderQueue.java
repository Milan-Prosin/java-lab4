package com.example.order.threads;

import com.example.order.model.Order;
import com.example.order.model.Product;

import java.util.LinkedList;

public class OrderQueue {

    private final LinkedList<Order<? extends Product>> items = new LinkedList<>();
    private final int capacity;
    private boolean closed = false;

    public OrderQueue(int capacity) {
        this.capacity = capacity;
    }

    public synchronized void put(Order<? extends Product> order) throws InterruptedException {
        while (items.size() == capacity && !closed) {
            wait();
        }
        if (closed) {
            throw new IllegalStateException("Черга замовлень закрита");
        }
        items.add(order);
        notifyAll();
    }

    public synchronized Order<? extends Product> take() throws InterruptedException {
        while (items.isEmpty() && !closed) {
            wait();
        }
        if (items.isEmpty()) {
            return null;
        }
        Order<? extends Product> order = items.removeFirst();
        notifyAll();
        return order;
    }

    public synchronized void close() {
        closed = true;
        notifyAll();
    }

    public synchronized int size() {
        return items.size();
    }
}
