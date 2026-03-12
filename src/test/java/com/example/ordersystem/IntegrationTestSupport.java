package com.example.ordersystem;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.dto.CheckoutRequest;
import com.example.ordersystem.dto.OrderItemRequest;
import com.example.ordersystem.repository.OrderRepository;
import com.example.ordersystem.service.EventHistoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;

abstract class IntegrationTestSupport {

    @Autowired
    protected OrderRepository orderRepository;

    @Autowired
    protected EventHistoryService eventHistoryService;

    @Autowired
    protected ObjectMapper objectMapper;

    @BeforeEach
    void resetState() {
        orderRepository.clear();
        eventHistoryService.clear();
    }

    protected CheckoutRequest checkoutRequest(PaymentMethod paymentMethod) {
        return new CheckoutRequest(
                "Alice",
                List.of(new OrderItemRequest("Spring in Action", 2, new BigDecimal("50.00"))),
                paymentMethod
        );
    }

    protected CheckoutRequest checkoutRequest(PaymentMethod paymentMethod, List<OrderItemRequest> items) {
        return new CheckoutRequest("Alice", items, paymentMethod);
    }

    protected OrderItemRequest item(String productName, int quantity, String unitPrice) {
        return new OrderItemRequest(productName, quantity, new BigDecimal(unitPrice));
    }
}

