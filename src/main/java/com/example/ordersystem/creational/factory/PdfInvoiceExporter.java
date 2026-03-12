package com.example.ordersystem.creational.factory;

import com.example.ordersystem.domain.InvoiceFormat;
import com.example.ordersystem.domain.Order;
import org.springframework.stereotype.Component;

@Component
public class PdfInvoiceExporter implements InvoiceExporter {

    @Override
    public InvoiceFormat supports() {
        return InvoiceFormat.PDF;
    }

    @Override
    public String export(Order order) {
        return """
                PDF-INVOICE
                orderId: %d
                customer: %s
                status: %s
                chargedAmount: %s
                """
                .formatted(order.getId(), order.getCustomerName(), order.getStatus(), order.getChargedAmount());
    }
}

