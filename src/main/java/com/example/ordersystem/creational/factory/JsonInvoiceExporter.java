package com.example.ordersystem.creational.factory;

import com.example.ordersystem.domain.InvoiceFormat;
import com.example.ordersystem.domain.Order;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class JsonInvoiceExporter implements InvoiceExporter {

    private final ObjectMapper objectMapper;

    public JsonInvoiceExporter(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public InvoiceFormat supports() {
        return InvoiceFormat.JSON;
    }

    @Override
    public String export(Order order) {
        Map<String, Object> payload = new LinkedHashMap<>();
        payload.put("orderId", order.getId());
        payload.put("customer", order.getCustomerName());
        payload.put("status", order.getStatus());
        payload.put("chargedAmount", order.getChargedAmount());

        try {
            return objectMapper.writeValueAsString(payload);
        } catch (JsonProcessingException exception) {
            throw new IllegalStateException("Unable to export invoice as JSON", exception);
        }
    }
}

