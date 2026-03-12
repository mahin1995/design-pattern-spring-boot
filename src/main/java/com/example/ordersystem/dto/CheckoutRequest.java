package com.example.ordersystem.dto;

import com.example.ordersystem.domain.PaymentMethod;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CheckoutRequest(
        @NotBlank(message = "customerName is required")
        String customerName,
        @NotEmpty(message = "items must not be empty")
        List<@Valid OrderItemRequest> items,
        @NotNull(message = "paymentMethod is required")
        PaymentMethod paymentMethod
) {
}

