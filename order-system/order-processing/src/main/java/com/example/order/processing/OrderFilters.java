package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;

import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public final class OrderFilters {

    public static final Comparator<Order<? extends Product>> BY_TOTAL = Comparator.comparingDouble(Order::getTotal);

    private OrderFilters() {
    }

    public static Predicate<Order<? extends Product>> totalAtLeast(double limit) {
        return order -> order.getTotal() >= limit;
    }

    public static Predicate<Order<? extends Product>> ofCategory(String category) {
        return order -> order.getProduct().getCategory().equals(category);
    }

    @SuppressWarnings("unchecked")
    public static <E extends Product> List<Order<E>> byType(List<? extends Order<? extends Product>> orders, Class<E> type) {
        return orders.stream()
                .filter(order -> type.isInstance(order.getProduct()))
                .map(order -> (Order<E>) order)
                .collect(Collectors.toList());
    }
}
