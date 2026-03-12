package com.example.ordersystem.creational.builder;

import com.example.ordersystem.domain.Order;
import com.example.ordersystem.domain.OrderStatus;
import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.dto.OrderSummaryResponse;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
public class OrderSummaryResponseBuilder {

    private Long orderId;
    private String customerName;
    private int itemCount;
    private BigDecimal totalAmount;
    private BigDecimal chargedAmount;
    private PaymentMethod paymentMethod;
    private OrderStatus status;
    private LocalDateTime createdAt;
    private String builderUsed;
    private final List<String> highlights = new ArrayList<>();

    public OrderSummaryResponseBuilder fromOrder(Order order) {
        this.orderId = order.getId();
        this.customerName = order.getCustomerName();
        this.itemCount = order.getItems().size();
        this.totalAmount = order.getTotalAmount();
        this.chargedAmount = order.getChargedAmount();
        this.paymentMethod = order.getPaymentMethod();
        this.status = order.getStatus();
        this.createdAt = order.getCreatedAt();
        return this;
    }

    public OrderSummaryResponseBuilder generatedBy(String builderUsed) {
        this.builderUsed = builderUsed;
        return this;
    }

    public OrderSummaryResponseBuilder addHighlight(String highlight) {
        this.highlights.add(highlight);
        return this;
    }

    public OrderSummaryResponse build() {
        OrderSummaryResponse response = new OrderSummaryResponse(
                orderId,
                customerName,
                itemCount,
                totalAmount,
                chargedAmount,
                paymentMethod,
                status,
                createdAt,
                builderUsed,
                List.copyOf(highlights)
        );
        reset();
        return response;
    }

    private void reset() {
        orderId = null;
        customerName = null;
        itemCount = 0;
        totalAmount = null;
        chargedAmount = null;
        paymentMethod = null;
        status = null;
        createdAt = null;
        builderUsed = null;
        highlights.clear();
    }
}

