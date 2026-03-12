package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.ordersystem.domain.FulfillmentType;
import com.example.ordersystem.domain.OrderStatus;
import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.dto.CheckoutResponse;
import com.example.ordersystem.dto.FulfillmentResponse;
import com.example.ordersystem.service.CheckoutService;
import com.example.ordersystem.service.FulfillmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FulfillmentServiceTest extends IntegrationTestSupport {

    @Autowired
    private CheckoutService checkoutService;

    @Autowired
    private FulfillmentService fulfillmentService;

    @Test
    void physicalFulfillmentKeepsTemplateOrderAndUsesPhysicalSteps() {
        CheckoutResponse checkout = checkoutService.checkout(checkoutRequest(PaymentMethod.CARD));

        FulfillmentResponse response = fulfillmentService.fulfill(checkout.orderId(), FulfillmentType.PHYSICAL);

        assertThat(response.templateUsed()).isEqualTo("PhysicalOrderFulfillmentService");
        assertThat(response.steps()).containsExactly(
                "Validated order %d before fulfillment".formatted(checkout.orderId()),
                "Reserved warehouse stock for order %d".formatted(checkout.orderId()),
                "Handed parcel for order %d to the courier".formatted(checkout.orderId()),
                "Sent fulfillment notification to Alice",
                "Order status updated to FULFILLED"
        );
        assertThat(response.status()).isEqualTo(OrderStatus.FULFILLED);
    }

    @Test
    void digitalFulfillmentKeepsTemplateOrderAndUsesDigitalSteps() {
        CheckoutResponse checkout = checkoutService.checkout(checkoutRequest(PaymentMethod.WALLET));

        FulfillmentResponse response = fulfillmentService.fulfill(checkout.orderId(), FulfillmentType.DIGITAL);

        assertThat(response.templateUsed()).isEqualTo("DigitalOrderFulfillmentService");
        assertThat(response.steps()).containsExactly(
                "Validated order %d before fulfillment".formatted(checkout.orderId()),
                "Allocated digital license for order %d".formatted(checkout.orderId()),
                "Delivered download link for order %d".formatted(checkout.orderId()),
                "Sent fulfillment notification to Alice",
                "Order status updated to FULFILLED"
        );
    }
}

