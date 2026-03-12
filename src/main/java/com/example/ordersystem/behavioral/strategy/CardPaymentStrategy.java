package com.example.ordersystem.behavioral.strategy;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.domain.PaymentResult;
import java.math.BigDecimal;
import java.math.RoundingMode;
import org.springframework.stereotype.Component;

@Component
public class CardPaymentStrategy implements PaymentStrategy {

    private static final BigDecimal CARD_FEE_RATE = new BigDecimal("0.02");

    @Override
    public PaymentMethod supports() {
        return PaymentMethod.CARD;
    }

    @Override
    public PaymentResult pay(String customerName, BigDecimal orderTotal) {
        BigDecimal fee = orderTotal.multiply(CARD_FEE_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal chargedAmount = orderTotal.add(fee);
        return new PaymentResult(
                "CardPaymentStrategy",
                chargedAmount,
                "Charged %s to %s's card including a %s gateway fee"
                        .formatted(chargedAmount, customerName, fee)
        );
    }
}

