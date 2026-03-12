package com.example.ordersystem.domain;

import java.util.List;

public record FulfillmentResult(String templateName, List<String> steps, OrderStatus finalStatus) {
}

