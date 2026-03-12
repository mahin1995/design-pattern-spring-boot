package com.example.ordersystem.controller;

import com.example.ordersystem.dto.EventHistoryResponse;
import com.example.ordersystem.service.OrderEventQueryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/events")
public class EventHistoryController {

    private final OrderEventQueryService orderEventQueryService;

    public EventHistoryController(OrderEventQueryService orderEventQueryService) {
        this.orderEventQueryService = orderEventQueryService;
    }

    @GetMapping("/order/{orderId}")
    public EventHistoryResponse getByOrderId(@PathVariable Long orderId) {
        return orderEventQueryService.getHistory(orderId);
    }
}

