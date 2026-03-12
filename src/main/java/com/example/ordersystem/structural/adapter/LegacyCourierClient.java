package com.example.ordersystem.structural.adapter;

import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class LegacyCourierClient {

    public LegacyCourierQuote fetchQuote(String orderReference, int parcelUnits, String declaredAmount) {
        BigDecimal declaredValue = new BigDecimal(declaredAmount);
        BigDecimal quote = declaredValue.multiply(new BigDecimal("0.08"))
                .add(BigDecimal.valueOf(parcelUnits * 5L));
        return new LegacyCourierQuote(
                "LegacyExpress",
                "3 days",
                quote.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString()
        );
    }
}

