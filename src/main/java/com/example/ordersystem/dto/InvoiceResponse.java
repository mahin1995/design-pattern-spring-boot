package com.example.ordersystem.dto;

import com.example.ordersystem.domain.InvoiceFormat;

public record InvoiceResponse(
        Long orderId,
        InvoiceFormat format,
        String exporterUsed,
        String content
) {
}

