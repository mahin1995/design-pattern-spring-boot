package com.example.ordersystem.dto;

import com.example.ordersystem.domain.ShippingProviderType;
import java.math.BigDecimal;

public record ShippingQuoteResponse(
        Long orderId,
        ShippingProviderType provider,
        String providerName,
        BigDecimal quoteAmount,
        int estimatedDays,
        String integrationStyle
) {
}

