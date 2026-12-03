package com.example.order.threads;

import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderException;
import com.example.order.processing.OrderProcessor;
import com.example.order.processing.internal.OrderValidator;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public class OrderDispatcher {

    private final OrderQueue queue;
    private final OrderValidator validator = new OrderValidator();
    private final Map<Class<? extends Product>, Consumer<Order<? extends Product>>> routes = new LinkedHashMap<>();
    private final List<Thread> workers = new ArrayList<>();

    private final AtomicInteger processed = new AtomicInteger();
    private final AtomicInteger failed = new AtomicInteger();
    private final AtomicInteger rejected = new AtomicInteger();

    private boolean paused = false;

    public OrderDispatcher(int queueCapacity) {
        this.queue = new OrderQueue(queueCapacity);
    }

    public <T extends Product> void register(Class<T> type, OrderProcessor<T> processor) {
        routes.put(type, order -> {
            try {
                processor.process(order);
                processed.incrementAndGet();
                System.out.println("[" + Thread.currentThread().getName() + "] оброблено: " + order);
            } catch (OrderException e) {
                failed.incrementAndGet();
                System.out.println("[" + Thread.currentThread().getName() + "] помилка: " + e.getMessage());
            }
        });
    }

    public void start(int workerCount) {
        for (int i = 1; i <= workerCount; i++) {
            Thread worker = new Thread(this::workerLoop, "worker-" + i);
            workers.add(worker);
            worker.start();
        }
    }

    public Thread startProducer(String name, List<? extends Order<? extends Product>> orders) {
        Runnable task = () -> {
            for (Order<? extends Product> order : orders) {
                try {
                    submit(order);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            System.out.println("[" + name + "] усі замовлення надіслано (" + orders.size() + ")");
        };
        Thread producer = new Thread(task, name);
        producer.start();
        return producer;
    }

    public void submit(Order<? extends Product> order) throws InterruptedException {
        try {
            validator.validate(order);
        } catch (OrderException e) {
            rejected.incrementAndGet();
            System.out.println("[" + Thread.currentThread().getName() + "] відхилено: " + e.getMessage());
            return;
        }
        queue.put(order);
    }

    public synchronized void pause() {
        paused = true;
    }

    public synchronized void resume() {
        paused = false;
        notifyAll();
    }

    private synchronized void waitIfPaused() throws InterruptedException {
        while (paused) {
            wait();
        }
    }

    private void workerLoop() {
        try {
            while (true) {
                Order<? extends Product> order = queue.take();
                if (order == null) {
                    break;
                }
                waitIfPaused();
                Optional<Consumer<Order<? extends Product>>> route = routes.entrySet().stream()
                        .filter(entry -> entry.getKey().isInstance(order.getProduct()))
                        .map(Map.Entry::getValue)
                        .findFirst();
                if (route.isPresent()) {
                    route.get().accept(order);
                } else {
                    failed.incrementAndGet();
                    System.out.println("[" + Thread.currentThread().getName() + "] немає обробника для " + order.getProduct().getClass().getSimpleName());
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("[" + Thread.currentThread().getName() + "] завершив роботу");
    }

    public void shutdown() throws InterruptedException {
        queue.close();
        for (Thread worker : workers) {
            worker.join();
        }
    }

    public int getProcessed() {
        return processed.get();
    }

    public int getFailed() {
        return failed.get();
    }

    public int getRejected() {
        return rejected.get();
    }
}
