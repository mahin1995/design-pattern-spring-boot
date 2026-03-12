package com.example.ordersystem.service;

import com.example.ordersystem.dto.EventHistoryEntryResponse;
import com.example.ordersystem.dto.EventHistoryResponse;
import org.springframework.stereotype.Service;

@Service
public class OrderEventQueryService {

    private final EventHistoryService eventHistoryService;

    public OrderEventQueryService(EventHistoryService eventHistoryService) {
        this.eventHistoryService = eventHistoryService;
    }

    public EventHistoryResponse getHistory(Long orderId) {
        return new EventHistoryResponse(
                orderId,
                eventHistoryService.getByOrderId(orderId).stream()
                        .map(event -> new EventHistoryEntryResponse(
                                event.listenerName(),
                                event.message(),
                                event.occurredAt()
                        ))
                        .toList()
        );
    }
}

