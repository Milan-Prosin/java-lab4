package com.example.order.app;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Order;
import com.example.order.model.Product;
import com.example.order.model.exception.OrderException;
import com.example.order.model.exception.OrderNotFoundException;
import com.example.order.processing.OrderBatch;
import com.example.order.processing.OrderFilters;
import com.example.order.processing.OrderHandler;
import com.example.order.processing.OrderProcessor;
import com.example.order.storage.OrderRepository;
import com.example.order.storage.StorageFactory;
import com.example.order.threads.OrderDispatcher;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static com.example.order.processing.OrderFilters.BY_TOTAL;

public class Main {

    public static void main(String[] args) throws Exception {
        DataGenerator generator = new DataGenerator(42);
        OrderRepository<Product> repository = StorageFactory.inMemory();

        OrderProcessor<Electronics> electronicsProcessor = new OrderProcessor<>(Electronics.class, repository, 20);
        OrderProcessor<Clothing> clothingProcessor = new OrderProcessor<>(Clothing.class, repository, 20);

        genericsDemo(generator, electronicsProcessor, clothingProcessor);
        exceptionsDemo(generator, electronicsProcessor, repository);
        lambdaDemo(repository);
        threadsDemo(generator, electronicsProcessor, clothingProcessor);
        accessDemo();
    }

    private static void genericsDemo(DataGenerator generator,
                                     OrderProcessor<Electronics> electronicsProcessor,
                                     OrderProcessor<Clothing> clothingProcessor) {
        System.out.println("=== 1. Узагальнений обробник замовлень ===");
        List<Order<Electronics>> electronicsOrders = generator.electronicsOrders(3);
        List<Order<Clothing>> clothingOrders = generator.clothingOrders(3);

        OrderHandler<Electronics> electronicsHandler = electronicsProcessor::process;
        OrderHandler<Clothing> clothingHandler = clothingProcessor::process;

        OrderBatch.Result r1 = OrderBatch.run(electronicsOrders, electronicsHandler);
        OrderBatch.Result r2 = OrderBatch.run(clothingOrders, clothingHandler);

        electronicsOrders.forEach(System.out::println);
        clothingOrders.forEach(System.out::println);
        System.out.println("Електроніка: успішно " + r1.success() + ", помилок " + r1.failed());
        System.out.println("Одяг: успішно " + r2.success() + ", помилок " + r2.failed());
    }

    private static void exceptionsDemo(DataGenerator generator,
                                       OrderProcessor<Electronics> electronicsProcessor,
                                       OrderRepository<Product> repository) {
        System.out.println();
        System.out.println("=== 2. Виключення при роботі з узагальненнями ===");

        Order<Clothing> wrongType = generator.clothingOrders(1).get(0);
        try {
            electronicsProcessor.process(wrongType);
        } catch (OrderException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        Order<Electronics> badQuantity = Order.of(generator.electronics(), 0);
        try {
            electronicsProcessor.process(badQuantity);
        } catch (OrderException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        try {
            repository.findById(9999);
        } catch (OrderNotFoundException e) {
            System.out.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        System.out.println("Статус замовлення з помилкою типу: " + wrongType.getStatus());
    }

    private static void lambdaDemo(OrderRepository<Product> repository) throws InterruptedException {
        System.out.println();
        System.out.println("=== 3. Лямбда-вирази та посилання на методи ===");

        List<Order<? extends Product>> all = new ArrayList<>(repository.findAll());

        List<Order<Electronics>> onlyElectronics = OrderFilters.byType(all, Electronics.class);
        System.out.println("Замовлень електроніки: " + onlyElectronics.size());

        System.out.println("Замовлення від 10000 грн, за зростанням суми:");
        all.stream()
                .filter(OrderFilters.totalAtLeast(10000))
                .sorted(BY_TOTAL)
                .forEach(System.out::println);

        List<Order<? extends Product>> clothesFromRepo = repository.find(OrderFilters.ofCategory("Одяг"));
        System.out.println("Одяг у сховищі: " + clothesFromRepo.size());

        Map<String, Double> sumByCategory = all.stream()
                .collect(Collectors.groupingBy(o -> o.getProduct().getCategory(), Collectors.summingDouble(Order::getTotal)));
        sumByCategory.forEach((category, sum) -> System.out.printf("%s: %.2f грн%n", category, sum));

        Runnable report = () -> System.out.println("Звіт сформовано в потоці " + Thread.currentThread().getName());
        Thread reportThread = new Thread(report, "report-thread");
        reportThread.start();
        reportThread.join();
    }

    private static void threadsDemo(DataGenerator generator,
                                    OrderProcessor<Electronics> electronicsProcessor,
                                    OrderProcessor<Clothing> clothingProcessor) throws InterruptedException {
        System.out.println();
        System.out.println("=== 4. Багатопотокова обробка ===");

        OrderDispatcher dispatcher = new OrderDispatcher(4);
        dispatcher.register(Electronics.class, electronicsProcessor);
        dispatcher.register(Clothing.class, clothingProcessor);

        List<Order<Electronics>> electronicsOrders = generator.electronicsOrders(6);
        List<Order<Clothing>> clothingOrders = generator.clothingOrders(6);
        electronicsOrders.add(Order.of(generator.electronics(), -1));

        dispatcher.start(3);
        Thread p1 = dispatcher.startProducer("producer-electronics", electronicsOrders);
        Thread p2 = dispatcher.startProducer("producer-clothing", clothingOrders);

        Thread.sleep(60);
        dispatcher.pause();
        System.out.println("--- обробку призупинено ---");
        Thread.sleep(200);
        dispatcher.resume();
        System.out.println("--- обробку відновлено ---");

        p1.join();
        p2.join();
        dispatcher.shutdown();

        System.out.println("Оброблено: " + dispatcher.getProcessed()
                + ", помилок: " + dispatcher.getFailed()
                + ", відхилено: " + dispatcher.getRejected());
    }

    private static void accessDemo() {
        System.out.println();
        System.out.println("=== 5. Контроль доступу між модулями ===");
        Module self = Main.class.getModule();
        Module storage = OrderRepository.class.getModule();
        Module processing = OrderProcessor.class.getModule();
        Module threads = OrderDispatcher.class.getModule();

        System.out.println("storage: com.example.order.storage.internal експортується для app: "
                + storage.isExported("com.example.order.storage.internal", self));
        System.out.println("processing: com.example.order.processing.internal експортується для app: "
                + processing.isExported("com.example.order.processing.internal", self));
        System.out.println("processing: com.example.order.processing.internal експортується для threads: "
                + processing.isExported("com.example.order.processing.internal", threads));

        try {
            Class<?> hidden = Class.forName("com.example.order.storage.internal.InMemoryOrderRepository");
            hidden.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            System.out.println("Створити внутрішній клас не вдалося: " + e.getClass().getSimpleName());
        }
    }
}
