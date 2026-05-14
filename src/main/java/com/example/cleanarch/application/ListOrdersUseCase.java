package com.example.cleanarch.application;

import com.example.cleanarch.domain.entities.Order;
import com.example.cleanarch.domain.interfaces.OrderRepository;

import java.util.List;

public class ListOrdersUseCase {
    private final OrderRepository orderRepository;

    public ListOrdersUseCase(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> execute(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public List<Order> executeAll() {
        return orderRepository.findAll();
    }
}
