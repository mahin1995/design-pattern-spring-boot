package com.example.ordersystem.behavioral.observer;

import com.example.ordersystem.service.EventHistoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);

    private final EventHistoryService eventHistoryService;

    public NotificationListener(EventHistoryService eventHistoryService) {
        this.eventHistoryService = eventHistoryService;
    }

    @EventListener
    public void onOrderPlaced(OrderPlacedEvent event) {
        String message = "Sent checkout confirmation to %s using %s".formatted(
                event.customerName(),
                event.paymentMethod()
        );
        log.info(message);
        eventHistoryService.record(event.orderId(), "NotificationListener", message);
    }
}

