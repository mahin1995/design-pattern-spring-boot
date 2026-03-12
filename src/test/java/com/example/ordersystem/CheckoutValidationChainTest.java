package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.service.CheckoutService;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CheckoutValidationChainTest extends IntegrationTestSupport {

    @Autowired
    private CheckoutService checkoutService;

    @Test
    void checkoutRejectsCashOnDeliveryOrdersAboveChainLimit() {
        assertThatThrownBy(() -> checkoutService.checkout(checkoutRequest(
                PaymentMethod.CASH_ON_DELIVERY,
                List.of(item("Laptop", 3, "100.00"))
        )))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("cash on delivery");
    }

    @Test
    void checkoutRejectsOrdersWithTooManyLineItems() {
        assertThatThrownBy(() -> checkoutService.checkout(checkoutRequest(
                PaymentMethod.CARD,
                List.of(
                        item("Book 1", 1, "10.00"),
                        item("Book 2", 1, "10.00"),
                        item("Book 3", 1, "10.00"),
                        item("Book 4", 1, "10.00"),
                        item("Book 5", 1, "10.00"),
                        item("Book 6", 1, "10.00")
                )
        )))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("at most 5 line items");
    }
}

