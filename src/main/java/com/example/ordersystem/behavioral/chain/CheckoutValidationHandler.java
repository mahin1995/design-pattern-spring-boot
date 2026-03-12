package com.example.ordersystem.behavioral.chain;

public abstract class CheckoutValidationHandler {

    private CheckoutValidationHandler next;

    public CheckoutValidationHandler linkWith(CheckoutValidationHandler next) {
        this.next = next;
        return next;
    }

    public final void handle(CheckoutValidationContext context) {
        validate(context);
        if (next != null) {
            next.handle(context);
        }
    }

    protected abstract void validate(CheckoutValidationContext context);
}

