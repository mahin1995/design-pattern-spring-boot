package com.example.ordersystem.structural.adapter;

import com.example.ordersystem.domain.Order;
import com.example.ordersystem.domain.ShippingProviderType;
import com.example.ordersystem.domain.ShippingQuote;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class LegacyExpressShippingAdapter implements ShippingQuoteProvider {

    private final LegacyCourierClient legacyCourierClient;

    public LegacyExpressShippingAdapter(LegacyCourierClient legacyCourierClient) {
        this.legacyCourierClient = legacyCourierClient;
    }

    @Override
    public ShippingProviderType supports() {
        return ShippingProviderType.LEGACY_EXPRESS;
    }

    @Override
    public ShippingQuote quote(Order order) {
        LegacyCourierQuote legacyQuote = legacyCourierClient.fetchQuote(
                "ORD-" + order.getId(),
                order.getItems().size(),
                order.getChargedAmount().toPlainString()
        );

        int estimatedDays = Integer.parseInt(legacyQuote.deliveryWindow().replace(" days", ""));
        return new ShippingQuote(
                supports(),
                legacyQuote.vendorLabel(),
                new BigDecimal(legacyQuote.totalCharge()),
                estimatedDays,
                "Adapter via LegacyExpressShippingAdapter"
        );
    }
}

