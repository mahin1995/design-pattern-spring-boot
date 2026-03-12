package com.example.ordersystem.behavioral.chain;

import com.example.ordersystem.domain.OrderItem;
import com.example.ordersystem.domain.PaymentMethod;
import java.math.BigDecimal;
import java.util.List;

public record CheckoutValidationContext(
        String customerName,
        List<OrderItem> items,
        PaymentMethod paymentMethod,
        BigDecimal totalAmount
) {
}

