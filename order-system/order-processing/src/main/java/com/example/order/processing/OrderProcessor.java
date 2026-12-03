package com.example.order.processing;

import com.example.order.model.Order;
import com.example.order.model.OrderStatus;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderException;
import com.example.order.model.exception.ProductTypeException;
import com.example.order.processing.internal.OrderValidator;
import com.example.order.storage.OrderRepository;

public class OrderProcessor<T extends Product> {

    private final Class<T> type;
    private final OrderRepository<? super T> repository;
    private final OrderValidator validator = new OrderValidator();
    private final long delayMillis;

    public OrderProcessor(Class<T> type, OrderRepository<? super T> repository, long delayMillis) {
        this.type = type;
        this.repository = repository;
        this.delayMillis = delayMillis;
    }

    public OrderProcessor(Class<T> type, OrderRepository<? super T> repository) {
        this(type, repository, 50);
    }

    public void process(Order<? extends Product> order) throws OrderException {
        Order<T> checked = checkType(order);
        try {
            validator.validate(checked);
            checked.setStatus(OrderStatus.PROCESSING);
            Thread.sleep(delayMillis);
            checked.setStatus(OrderStatus.DONE);
            repository.save(checked);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            checked.setStatus(OrderStatus.FAILED);
            throw new OrderException("Обробку замовлення #" + checked.getId() + " перервано", e);
        } catch (OrderException e) {
            checked.setStatus(OrderStatus.FAILED);
            throw e;
        }
    }

    @SuppressWarnings("unchecked")
    private Order<T> checkType(Order<? extends Product> order) throws ProductTypeException {
        Product product = order.getProduct();
        if (!type.isInstance(product)) {
            order.setStatus(OrderStatus.FAILED);
            throw new ProductTypeException(type, product.getClass());
        }
        return (Order<T>) order;
    }

    public Class<T> getType() {
        return type;
    }
}
