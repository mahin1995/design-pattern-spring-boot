package com.example.ordersystem.structural.adapter;

import com.example.ordersystem.domain.Order;
import com.example.ordersystem.domain.ShippingProviderType;
import com.example.ordersystem.domain.ShippingQuote;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

@Component
public class NativeFastShippingProvider implements ShippingQuoteProvider {

    @Override
    public ShippingProviderType supports() {
        return ShippingProviderType.NATIVE_FAST;
    }

    @Override
    public ShippingQuote quote(Order order) {
        BigDecimal quoteAmount = order.getChargedAmount()
                .multiply(new BigDecimal("0.10"))
                .add(BigDecimal.valueOf(order.getItems().size() * 3L))
                .setScale(2, RoundingMode.HALF_UP);
        return new ShippingQuote(
                supports(),
                "NativeFast",
                quoteAmount,
                2,
                "Native provider without adapter"
        );
    }
}

