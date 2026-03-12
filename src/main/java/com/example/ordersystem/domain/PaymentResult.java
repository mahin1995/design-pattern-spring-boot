package com.example.ordersystem.domain;

import java.math.BigDecimal;

public record PaymentResult(String strategyName, BigDecimal chargedAmount, String summary) {
}

