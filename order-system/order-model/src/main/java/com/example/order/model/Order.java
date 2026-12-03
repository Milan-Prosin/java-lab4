package com.example.order.model;

import java.util.concurrent.atomic.AtomicLong;

public class Order<T extends Product> {

    private static final AtomicLong counter = new AtomicLong();

    private final long id;
    private final T product;
    private final int quantity;
    private volatile OrderStatus status = OrderStatus.NEW;

    public Order(T product, int quantity) {
        this.id = counter.incrementAndGet();
        this.product = product;
        this.quantity = quantity;
    }

    public static <T extends Product> Order<T> of(T product, int quantity) {
        return new Order<>(product, quantity);
    }

    public long getId() {
        return id;
    }

    public T getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public double getTotal() {
        return product.getPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("Замовлення #%d [%s: %s] x%d = %.2f грн, %s",
                id, product.getCategory(), product.getName(), quantity, getTotal(), status.getTitle());
    }
}
