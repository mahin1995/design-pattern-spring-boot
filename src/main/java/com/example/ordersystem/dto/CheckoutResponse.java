package com.example.ordersystem.dto;

import com.example.ordersystem.domain.OrderStatus;
import com.example.ordersystem.domain.PaymentMethod;
import java.math.BigDecimal;

public record CheckoutResponse(
        Long orderId,
        String customerName,
        BigDecimal totalAmount,
        BigDecimal chargedAmount,
        PaymentMethod paymentMethod,
        String strategyUsed,
        String paymentSummary,
        OrderStatus status
) {
}

