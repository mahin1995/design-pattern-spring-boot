package com.example.ordersystem.behavioral.chain;

import org.springframework.stereotype.Component;

@Component
public class CheckoutValidationChain {

    private final CheckoutValidationHandler head;

    public CheckoutValidationChain(
            MaxItemCountValidationHandler maxItemCountValidationHandler,
            CashOnDeliveryLimitValidationHandler cashOnDeliveryLimitValidationHandler,
            WalletBalanceValidationHandler walletBalanceValidationHandler
    ) {
        this.head = maxItemCountValidationHandler;
        maxItemCountValidationHandler
                .linkWith(cashOnDeliveryLimitValidationHandler)
                .linkWith(walletBalanceValidationHandler);
    }

    public void validate(CheckoutValidationContext context) {
        head.handle(context);
    }
}

