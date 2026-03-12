package com.example.ordersystem.behavioral.strategy;

import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.domain.PaymentResult;
import java.math.BigDecimal;

public interface PaymentStrategy {

    PaymentMethod supports();

    PaymentResult pay(String customerName, BigDecimal orderTotal);
}

