package com.example.ordersystem.dto;

import com.example.ordersystem.domain.FulfillmentType;
import com.example.ordersystem.domain.OrderStatus;
import java.util.List;

public record FulfillmentResponse(
        Long orderId,
        FulfillmentType type,
        String templateUsed,
        List<String> steps,
        OrderStatus status
) {
}

