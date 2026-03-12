package com.example.ordersystem.service;

import com.example.ordersystem.behavioral.chain.CheckoutValidationChain;
import com.example.ordersystem.behavioral.chain.CheckoutValidationContext;
import com.example.ordersystem.domain.Order;
import com.example.ordersystem.domain.OrderItem;
import com.example.ordersystem.domain.OrderStatus;
import com.example.ordersystem.domain.PaymentMethod;
import com.example.ordersystem.domain.PaymentResult;
import com.example.ordersystem.dto.CheckoutRequest;
import com.example.ordersystem.dto.CheckoutResponse;
import com.example.ordersystem.behavioral.observer.OrderPlacedEvent;
import com.example.ordersystem.repository.OrderRepository;
import com.example.ordersystem.behavioral.strategy.PaymentStrategy;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private static final Logger log = LoggerFactory.getLogger(CheckoutService.class);

    private final Map<PaymentMethod, PaymentStrategy> strategies;
    private final CheckoutValidationChain checkoutValidationChain;
    private final OrderRepository orderRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    public CheckoutService(
            List<PaymentStrategy> strategies,
            CheckoutValidationChain checkoutValidationChain,
            OrderRepository orderRepository,
            ApplicationEventPublisher applicationEventPublisher
    ) {
        this.strategies = strategies.stream()
                .collect(Collectors.toMap(PaymentStrategy::supports, Function.identity()));
        this.checkoutValidationChain = checkoutValidationChain;
        this.orderRepository = orderRepository;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public CheckoutResponse checkout(CheckoutRequest request) {
        List<OrderItem> items = request.items().stream()
                .map(item -> new OrderItem(item.productName(), item.quantity(), item.unitPrice()))
                .toList();
        BigDecimal totalAmount = calculateTotal(items);
        checkoutValidationChain.validate(new CheckoutValidationContext(
                request.customerName(),
                items,
                request.paymentMethod(),
                totalAmount
        ));
        PaymentStrategy strategy = getStrategy(request.paymentMethod());
        PaymentResult paymentResult = strategy.pay(request.customerName(), totalAmount);

        Order savedOrder = orderRepository.save(new Order(
                null,
                request.customerName(),
                items,
                request.paymentMethod(),
                totalAmount,
                paymentResult.chargedAmount(),
                OrderStatus.PLACED,
                LocalDateTime.now()
        ));

        log.info("Placed order {} with {} for {}", savedOrder.getId(), paymentResult.strategyName(), request.customerName());

        applicationEventPublisher.publishEvent(new OrderPlacedEvent(
                savedOrder.getId(),
                savedOrder.getCustomerName(),
                savedOrder.getItems().size(),
                savedOrder.getChargedAmount(),
                savedOrder.getPaymentMethod()
        ));

        return new CheckoutResponse(
                savedOrder.getId(),
                savedOrder.getCustomerName(),
                savedOrder.getTotalAmount(),
                savedOrder.getChargedAmount(),
                savedOrder.getPaymentMethod(),
                paymentResult.strategyName(),
                paymentResult.summary(),
                savedOrder.getStatus()
        );
    }

    private PaymentStrategy getStrategy(PaymentMethod paymentMethod) {
        PaymentStrategy strategy = strategies.get(paymentMethod);
        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment method: " + paymentMethod);
        }
        return strategy;
    }

    private BigDecimal calculateTotal(List<OrderItem> items) {
        return items.stream()
                .map(item -> item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }
}

