package com.example.order.storage;

import com.example.order.model.Product;
import com.example.order.storage.internal.InMemoryOrderRepository;

public final class StorageFactory {

    private StorageFactory() {
    }

    public static <T extends Product> OrderRepository<T> inMemory() {
        return new InMemoryOrderRepository<>();
    }
}
