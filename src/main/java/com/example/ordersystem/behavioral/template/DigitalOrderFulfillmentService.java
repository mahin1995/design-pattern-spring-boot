package com.example.ordersystem.behavioral.template;

import com.example.ordersystem.domain.FulfillmentType;
import com.example.ordersystem.domain.Order;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class DigitalOrderFulfillmentService extends OrderFulfillmentTemplate {

    @Override
    public FulfillmentType supports() {
        return FulfillmentType.DIGITAL;
    }

    @Override
    protected String templateName() {
        return "DigitalOrderFulfillmentService";
    }

    @Override
    protected void reserve(Order order, List<String> steps) {
        steps.add("Allocated digital license for order %d".formatted(order.getId()));
    }

    @Override
    protected void dispatch(Order order, List<String> steps) {
        steps.add("Delivered download link for order %d".formatted(order.getId()));
    }
}

