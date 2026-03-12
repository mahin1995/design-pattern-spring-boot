package com.example.ordersystem.dto;

import com.example.ordersystem.domain.OrderStatus;
import com.example.ordersystem.domain.PaymentMethod;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderSummaryResponse(
        Long orderId,
        String customerName,
        int itemCount,
        BigDecimal totalAmount,
        BigDecimal chargedAmount,
        PaymentMethod paymentMethod,
        OrderStatus status,
        LocalDateTime createdAt,
        String builderUsed,
        List<String> highlights
) {
}

