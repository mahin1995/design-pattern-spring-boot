package com.example.ordersystem.structural.adapter;

import com.example.ordersystem.domain.Order;
import com.example.ordersystem.domain.ShippingProviderType;
import com.example.ordersystem.domain.ShippingQuote;

public interface ShippingQuoteProvider {

    ShippingProviderType supports();

    ShippingQuote quote(Order order);
}

