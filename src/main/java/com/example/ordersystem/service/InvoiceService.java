package com.example.ordersystem.service;

import com.example.ordersystem.domain.InvoiceFormat;
import com.example.ordersystem.domain.Order;
import com.example.ordersystem.dto.InvoiceResponse;
import com.example.ordersystem.exception.OrderNotFoundException;
import com.example.ordersystem.creational.factory.InvoiceExporter;
import com.example.ordersystem.creational.factory.InvoiceExporterFactory;
import com.example.ordersystem.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class InvoiceService {

    private final OrderRepository orderRepository;
    private final InvoiceExporterFactory invoiceExporterFactory;

    public InvoiceService(OrderRepository orderRepository, InvoiceExporterFactory invoiceExporterFactory) {
        this.orderRepository = orderRepository;
        this.invoiceExporterFactory = invoiceExporterFactory;
    }

    public InvoiceResponse generateInvoice(Long orderId, InvoiceFormat format) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        InvoiceExporter exporter = invoiceExporterFactory.getExporter(format);
        return new InvoiceResponse(orderId, format, exporter.getClass().getSimpleName(), exporter.export(order));
    }
}

