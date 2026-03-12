package com.example.ordersystem.exception;

public class OrderNotFoundException extends RuntimeException {

    public OrderNotFoundException(Long orderId) {
        super("Order %d was not found".formatted(orderId));
    }
}

