package com.example.ordersystem.repository;

import com.example.ordersystem.domain.Order;
import java.util.Optional;

public interface OrderRepository {

    Order save(Order order);

    Optional<Order> findById(Long orderId);

    void clear();
}

