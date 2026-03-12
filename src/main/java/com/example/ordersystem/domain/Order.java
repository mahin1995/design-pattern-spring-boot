package com.example.ordersystem.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class Order {

    private Long id;
    private final String customerName;
    private final List<OrderItem> items;
    private final PaymentMethod paymentMethod;
    private final BigDecimal totalAmount;
    private final BigDecimal chargedAmount;
    private OrderStatus status;
    private final LocalDateTime createdAt;

    public Order(
            Long id,
            String customerName,
            List<OrderItem> items,
            PaymentMethod paymentMethod,
            BigDecimal totalAmount,
            BigDecimal chargedAmount,
            OrderStatus status,
            LocalDateTime createdAt
    ) {
        this.id = id;
        this.customerName = customerName;
        this.items = List.copyOf(items);
        this.paymentMethod = paymentMethod;
        this.totalAmount = totalAmount;
        this.chargedAmount = chargedAmount;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getChargedAmount() {
        return chargedAmount;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}

