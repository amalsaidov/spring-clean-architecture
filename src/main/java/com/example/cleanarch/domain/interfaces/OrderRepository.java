package com.example.cleanarch.domain.interfaces;

import com.example.cleanarch.domain.entities.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(String orderId);
    List<Order> findByCustomerId(String customerId);
    List<Order> findAll();
    void delete(String orderId);
}
