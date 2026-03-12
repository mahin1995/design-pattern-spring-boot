package com.example.ordersystem.creational.factory;

import com.example.ordersystem.domain.InvoiceFormat;
import com.example.ordersystem.domain.Order;
import org.springframework.stereotype.Component;

@Component
public class CsvInvoiceExporter implements InvoiceExporter {

    @Override
    public InvoiceFormat supports() {
        return InvoiceFormat.CSV;
    }

    @Override
    public String export(Order order) {
        return "orderId,customer,status,chargedAmount%n%d,%s,%s,%s"
                .formatted(order.getId(), order.getCustomerName(), order.getStatus(), order.getChargedAmount());
    }
}

