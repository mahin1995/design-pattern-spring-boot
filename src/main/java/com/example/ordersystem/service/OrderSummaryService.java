package com.example.ordersystem.service;

import com.example.ordersystem.creational.builder.OrderSummaryResponseBuilder;
import com.example.ordersystem.domain.Order;
import com.example.ordersystem.dto.OrderSummaryResponse;
import com.example.ordersystem.exception.OrderNotFoundException;
import com.example.ordersystem.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderSummaryService {

    private final OrderRepository orderRepository;

    public OrderSummaryService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderSummaryResponse getSummary(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));

        return new OrderSummaryResponseBuilder()
                .fromOrder(order)
                .generatedBy("OrderSummaryResponseBuilder")
                .addHighlight("Strategy pattern picked " + order.getPaymentMethod() + " at checkout")
                .addHighlight("Observer events can be inspected at /api/events/order/" + orderId)
                .addHighlight("Current lifecycle state is " + order.getStatus())
                .build();
    }
}

