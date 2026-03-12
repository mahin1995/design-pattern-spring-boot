package com.example.ordersystem.behavioral.template;

import com.example.ordersystem.domain.FulfillmentType;
import com.example.ordersystem.domain.Order;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class PhysicalOrderFulfillmentService extends OrderFulfillmentTemplate {

    @Override
    public FulfillmentType supports() {
        return FulfillmentType.PHYSICAL;
    }

    @Override
    protected String templateName() {
        return "PhysicalOrderFulfillmentService";
    }

    @Override
    protected void reserve(Order order, List<String> steps) {
        steps.add("Reserved warehouse stock for order %d".formatted(order.getId()));
    }

    @Override
    protected void dispatch(Order order, List<String> steps) {
        steps.add("Handed parcel for order %d to the courier".formatted(order.getId()));
    }
}

