package com.example.ordersystem.behavioral.strategy;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.domain.PaymentResult;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

@Component
public class WalletPaymentStrategy implements PaymentStrategy {

    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.05");

    @Override
    public PaymentMethod supports() {
        return PaymentMethod.WALLET;
    }

    @Override
    public PaymentResult pay(String customerName, BigDecimal orderTotal) {
        BigDecimal discount = orderTotal.multiply(DISCOUNT_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal chargedAmount = orderTotal.subtract(discount);
        return new PaymentResult(
                "WalletPaymentStrategy",
                chargedAmount,
                "Charged %s from %s's wallet after a %s loyalty discount"
                        .formatted(chargedAmount, customerName, discount)
        );
    }
}

