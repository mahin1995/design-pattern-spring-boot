package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.dto.CheckoutResponse;
import com.example.ordersystem.dto.OrderSummaryResponse;
import com.example.ordersystem.service.CheckoutService;
import com.example.ordersystem.service.OrderSummaryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class OrderSummaryServiceTest extends IntegrationTestSupport {

    @Autowired
    private CheckoutService checkoutService;

    @Autowired
    private OrderSummaryService orderSummaryService;

    @Test
    void summaryIsBuiltWithBuilderMetadataAndHighlights() {
        CheckoutResponse checkout = checkoutService.checkout(checkoutRequest(PaymentMethod.WALLET));

        OrderSummaryResponse summary = orderSummaryService.getSummary(checkout.orderId());

        assertThat(summary.builderUsed()).isEqualTo("OrderSummaryResponseBuilder");
        assertThat(summary.itemCount()).isEqualTo(1);
        assertThat(summary.highlights()).anyMatch(text -> text.contains("Strategy pattern picked WALLET"));
        assertThat(summary.highlights()).anyMatch(text -> text.contains("Observer events can be inspected"));
    }
}

