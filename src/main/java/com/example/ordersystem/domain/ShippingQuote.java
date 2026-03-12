package com.example.ordersystem.domain;

import java.math.BigDecimal;

public record ShippingQuote(
        ShippingProviderType providerType,
        String providerName,
        BigDecimal quoteAmount,
        int estimatedDays,
        String integrationStyle
) {
}

