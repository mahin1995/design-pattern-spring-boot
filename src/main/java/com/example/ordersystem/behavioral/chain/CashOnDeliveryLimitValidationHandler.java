package com.example.ordersystem.behavioral.chain;

import com.example.ordersystem.domain.PaymentMethod;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class CashOnDeliveryLimitValidationHandler extends CheckoutValidationHandler {

    private static final BigDecimal CASH_ON_DELIVERY_LIMIT = new BigDecimal("250.00");

    @Override
    protected void validate(CheckoutValidationContext context) {
        if (context.paymentMethod() == PaymentMethod.CASH_ON_DELIVERY
                && context.totalAmount().compareTo(CASH_ON_DELIVERY_LIMIT) > 0) {
            throw new IllegalArgumentException(
                    "Chain validation failed: cash on delivery is limited to orders up to 250.00"
            );
        }
    }
}

