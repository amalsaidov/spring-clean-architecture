package com.example.cleanarch.application;

import com.example.cleanarch.domain.entities.Order;
import com.example.cleanarch.domain.exceptions.OrderNotFoundException;
import com.example.cleanarch.domain.interfaces.OrderRepository;

public class GetOrderUseCase {
    private final OrderRepository orderRepository;

    public GetOrderUseCase(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public Order execute(String orderId) {
        return orderRepository.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException(orderId));
    }
}
