package com.example.ordersystem.behavioral.observer;

import com.example.ordersystem.service.EventHistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class InventoryListener {

    private static final Logger log = LoggerFactory.getLogger(InventoryListener.class);

    private final EventHistoryService eventHistoryService;

    public InventoryListener(EventHistoryService eventHistoryService) {
        this.eventHistoryService = eventHistoryService;
    }

    @EventListener
    public void onOrderPlaced(OrderPlacedEvent event) {
        String message = "Reserved inventory for %d items on order %d".formatted(event.itemCount(), event.orderId());
        log.info(message);
        eventHistoryService.record(event.orderId(), "InventoryListener", message);
    }
}

