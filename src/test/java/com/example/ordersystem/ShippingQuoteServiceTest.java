package com.example.ordersystem;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.domain.ShippingProviderType;
import com.example.ordersystem.dto.CheckoutResponse;
import com.example.ordersystem.dto.ShippingQuoteResponse;
import com.example.ordersystem.service.CheckoutService;
import com.example.ordersystem.service.ShippingQuoteService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ShippingQuoteServiceTest extends IntegrationTestSupport {

    @Autowired
    private CheckoutService checkoutService;

    @Autowired
    private ShippingQuoteService shippingQuoteService;

    @Test
    void adapterProviderReturnsQuoteUsingLegacyIntegrationStyle() {
        CheckoutResponse checkout = checkoutService.checkout(checkoutRequest(PaymentMethod.CARD));

        ShippingQuoteResponse response = shippingQuoteService.getQuote(
                checkout.orderId(),
                ShippingProviderType.LEGACY_EXPRESS
        );

        assertThat(response.providerName()).isEqualTo("LegacyExpress");
        assertThat(response.integrationStyle()).isEqualTo("Adapter via LegacyExpressShippingAdapter");
        assertThat(response.quoteAmount()).isEqualByComparingTo("13.16");
    }

    @Test
    void nativeProviderReturnsQuoteWithoutAdapter() {
        CheckoutResponse checkout = checkoutService.checkout(checkoutRequest(PaymentMethod.CARD));

        ShippingQuoteResponse response = shippingQuoteService.getQuote(
                checkout.orderId(),
                ShippingProviderType.NATIVE_FAST
        );

        assertThat(response.providerName()).isEqualTo("NativeFast");
        assertThat(response.integrationStyle()).isEqualTo("Native provider without adapter");
        assertThat(response.quoteAmount()).isEqualByComparingTo("13.20");
    }
}

