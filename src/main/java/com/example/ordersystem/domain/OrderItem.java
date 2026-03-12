package com.example.ordersystem.domain;

import java.math.BigDecimal;

public class OrderItem {

    private final String productName;
    private final int quantity;
    private final BigDecimal unitPrice;

    public OrderItem(String productName, int quantity, BigDecimal unitPrice) {
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}

