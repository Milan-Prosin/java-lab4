package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderException;

import java.util.List;

public final class OrderBatch {

    public record Result(int success, int failed) {
    }

    private OrderBatch() {
    }

    public static <T extends Product> Result run(List<Order<T>> orders, OrderHandler<T> handler) {
        int success = 0;
        int failed = 0;
        for (Order<T> order : orders) {
            try {
                handler.handle(order);
                success++;
            } catch (OrderException e) {
                failed++;
                System.out.println("  помилка: " + e.getMessage());
            }
        }
        return new Result(success, failed);
    }
}
