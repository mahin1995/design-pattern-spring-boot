package com.example.ordersystem.service;

import com.example.ordersystem.domain.FulfillmentResult;
import com.example.ordersystem.domain.FulfillmentType;
import com.example.ordersystem.domain.Order;
import com.example.ordersystem.dto.FulfillmentResponse;
import com.example.ordersystem.exception.OrderNotFoundException;
import com.example.ordersystem.repository.OrderRepository;
import com.example.ordersystem.behavioral.template.OrderFulfillmentTemplate;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class FulfillmentService {

    private final OrderRepository orderRepository;
    private final Map<FulfillmentType, OrderFulfillmentTemplate> templates;

    public FulfillmentService(OrderRepository orderRepository, List<OrderFulfillmentTemplate> templates) {
        this.orderRepository = orderRepository;
        this.templates = templates.stream()
                .collect(Collectors.toMap(OrderFulfillmentTemplate::supports, Function.identity()));
    }

    public FulfillmentResponse fulfill(Long orderId, FulfillmentType type) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        OrderFulfillmentTemplate template = templates.get(type);
        if (template == null) {
            throw new IllegalArgumentException("Unsupported fulfillment type: " + type);
        }
        FulfillmentResult result = template.fulfill(order);
        orderRepository.save(order);
        return new FulfillmentResponse(orderId, type, result.templateName(), result.steps(), result.finalStatus());
    }
}

