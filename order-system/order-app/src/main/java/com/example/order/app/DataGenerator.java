package com.example.order.app;

import com.example.order.model.Clothing;
import com.example.order.model.Electronics;
import com.example.order.model.Order;
import com.example.order.model.Size;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class DataGenerator {

    private final Faker faker;
    private final Random random;

    public DataGenerator(long seed) {
        this.random = new Random(seed);
        this.faker = new Faker(random);
    }

    public Electronics electronics() {
        return Electronics.builder()
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 500, 40000))
                .brand(faker.company().name())
                .warrantyMonths(6 * (1 + random.nextInt(4)))
                .build();
    }

    public Clothing clothing() {
        Size[] sizes = Size.values();
        return Clothing.builder()
                .name(faker.commerce().productName())
                .price(faker.number().randomDouble(2, 200, 6000))
                .size(sizes[random.nextInt(sizes.length)])
                .material(faker.commerce().material())
                .color(faker.color().name())
                .build();
    }

    public List<Order<Electronics>> electronicsOrders(int count) {
        List<Order<Electronics>> orders = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            orders.add(Order.of(electronics(), 1 + random.nextInt(3)));
        }
        return orders;
    }

    public List<Order<Clothing>> clothingOrders(int count) {
        List<Order<Clothing>> orders = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            orders.add(Order.of(clothing(), 1 + random.nextInt(5)));
        }
        return orders;
    }
}
