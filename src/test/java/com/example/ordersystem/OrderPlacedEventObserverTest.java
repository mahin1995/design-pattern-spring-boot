package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.dto.CheckoutResponse;
import com.example.ordersystem.service.CheckoutService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OrderPlacedEventObserverTest extends IntegrationTestSupport {

    @Autowired
    private CheckoutService checkoutService;

    @Test
    void checkoutPublishesOrderPlacedEventToAllListeners() {
        CheckoutResponse response = checkoutService.checkout(checkoutRequest(PaymentMethod.CARD));

        assertThat(eventHistoryService.getByOrderId(response.orderId()))
                .extracting(event -> event.listenerName())
                .containsExactlyInAnyOrder("InventoryListener", "NotificationListener", "AuditListener");
    }
}

