package com.example.order.model.exception;

public class ProductTypeException extends OrderException {

    private final Class<?> expected;
    private final Class<?> actual;

    public ProductTypeException(Class<?> expected, Class<?> actual) {
        super("Очікувався товар типу " + expected.getSimpleName() + ", а отримано " + actual.getSimpleName());
        this.expected = expected;
        this.actual = actual;
    }

    public Class<?> getExpected() {
        return expected;
    }

    public Class<?> getActual() {
        return actual;
    }
}
