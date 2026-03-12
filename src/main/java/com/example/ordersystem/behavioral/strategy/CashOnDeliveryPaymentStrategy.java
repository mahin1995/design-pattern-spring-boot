package com.example.ordersystem.behavioral.strategy;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.domain.PaymentResult;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class CashOnDeliveryPaymentStrategy implements PaymentStrategy {

    private static final BigDecimal HANDLING_FEE = new BigDecimal("15.00");

    @Override
    public PaymentMethod supports() {
        return PaymentMethod.CASH_ON_DELIVERY;
    }

    @Override
    public PaymentResult pay(String customerName, BigDecimal orderTotal) {
        BigDecimal chargedAmount = orderTotal.add(HANDLING_FEE);
        return new PaymentResult(
                "CashOnDeliveryPaymentStrategy",
                chargedAmount,
                "Marked %s for cash collection on delivery with a %s handling fee"
                        .formatted(chargedAmount, HANDLING_FEE)
        );
    }
}

