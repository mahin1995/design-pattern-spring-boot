package com.example.ordersystem.behavioral.template;

import com.example.ordersystem.domain.FulfillmentResult;
import com.example.ordersystem.domain.FulfillmentType;
import com.example.ordersystem.domain.Order;
import com.example.ordersystem.domain.OrderStatus;
import java.util.ArrayList;
import java.util.List;

public abstract class OrderFulfillmentTemplate {

    public final FulfillmentResult fulfill(Order order) {
        List<String> steps = new ArrayList<>();
        validate(order, steps);
        reserve(order, steps);
        dispatch(order, steps);
        notifyCustomer(order, steps);
        order.setStatus(OrderStatus.FULFILLED);
        steps.add("Order status updated to FULFILLED");
        return new FulfillmentResult(templateName(), List.copyOf(steps), order.getStatus());
    }

    public abstract FulfillmentType supports();

    protected abstract String templateName();

    protected abstract void reserve(Order order, List<String> steps);

    protected abstract void dispatch(Order order, List<String> steps);

    private void validate(Order order, List<String> steps) {
        steps.add("Validated order %d before fulfillment".formatted(order.getId()));
    }

    private void notifyCustomer(Order order, List<String> steps) {
        steps.add("Sent fulfillment notification to %s".formatted(order.getCustomerName()));
    }
}

