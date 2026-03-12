package com.example.ordersystem.behavioral.observer;

import com.example.ordersystem.domain.PaymentMethod;
import java.math.BigDecimal;

public record OrderPlacedEvent(
        Long orderId,
        String customerName,
        int itemCount,
        BigDecimal chargedAmount,
        PaymentMethod paymentMethod
) {
}

