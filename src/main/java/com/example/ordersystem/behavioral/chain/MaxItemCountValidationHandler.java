package com.example.ordersystem.behavioral.chain;

import org.springframework.stereotype.Component;

@Component
public class MaxItemCountValidationHandler extends CheckoutValidationHandler {

    private static final int MAX_ITEMS = 5;

    @Override
    protected void validate(CheckoutValidationContext context) {
        if (context.items().size() > MAX_ITEMS) {
            throw new IllegalArgumentException("Chain validation failed: checkout supports at most 5 line items");
        }
    }
}

