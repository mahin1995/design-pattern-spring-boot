package com.example.ordersystem.behavioral.chain;

import com.example.ordersystem.domain.PaymentMethod;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class WalletBalanceValidationHandler extends CheckoutValidationHandler {

    private static final BigDecimal WALLET_BALANCE_LIMIT = new BigDecimal("500.00");

    @Override
    protected void validate(CheckoutValidationContext context) {
        if (context.paymentMethod() == PaymentMethod.WALLET
                && context.totalAmount().compareTo(WALLET_BALANCE_LIMIT) > 0) {
            throw new IllegalArgumentException(
                    "Chain validation failed: wallet payments are limited to 500.00 in this demo"
            );
        }
    }
}

