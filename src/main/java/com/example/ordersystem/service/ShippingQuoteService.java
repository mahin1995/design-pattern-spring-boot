package com.example.ordersystem.service;

import com.example.ordersystem.structural.adapter.ShippingQuoteProvider;
import com.example.ordersystem.domain.Order;
import com.example.ordersystem.domain.ShippingProviderType;
import com.example.ordersystem.domain.ShippingQuote;
import com.example.ordersystem.dto.ShippingQuoteResponse;
import com.example.ordersystem.exception.OrderNotFoundException;
import com.example.ordersystem.repository.OrderRepository;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ShippingQuoteService {

    private final OrderRepository orderRepository;
    private final Map<ShippingProviderType, ShippingQuoteProvider> providers;

    public ShippingQuoteService(OrderRepository orderRepository, List<ShippingQuoteProvider> providers) {
        this.orderRepository = orderRepository;
        this.providers = providers.stream()
                .collect(Collectors.toMap(ShippingQuoteProvider::supports, Function.identity()));
    }

    public ShippingQuoteResponse getQuote(Long orderId, ShippingProviderType providerType) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new OrderNotFoundException(orderId));
        ShippingQuoteProvider provider = providers.get(providerType);
        if (provider == null) {
            throw new IllegalArgumentException("Unsupported shipping provider: " + providerType);
        }

        ShippingQuote quote = provider.quote(order);
        return new ShippingQuoteResponse(
                orderId,
                quote.providerType(),
                quote.providerName(),
                quote.quoteAmount(),
                quote.estimatedDays(),
                quote.integrationStyle()
        );
    }
}

