package com.example.ordersystem.behavioral.observer;

import com.example.ordersystem.service.EventHistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AuditListener {

    private static final Logger log = LoggerFactory.getLogger(AuditListener.class);

    private final EventHistoryService eventHistoryService;

    public AuditListener(EventHistoryService eventHistoryService) {
        this.eventHistoryService = eventHistoryService;
    }

    @EventListener
    public void onOrderPlaced(OrderPlacedEvent event) {
        String message = "Recorded audit trail for order %d with charged amount %s"
                .formatted(event.orderId(), event.chargedAmount());
        log.info(message);
        eventHistoryService.record(event.orderId(), "AuditListener", message);
    }
}

