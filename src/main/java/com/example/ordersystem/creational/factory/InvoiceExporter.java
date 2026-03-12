package com.example.ordersystem.creational.factory;

import com.example.ordersystem.domain.InvoiceFormat;
import com.example.ordersystem.domain.Order;

public interface InvoiceExporter {

    InvoiceFormat supports();

    String export(Order order);
}

