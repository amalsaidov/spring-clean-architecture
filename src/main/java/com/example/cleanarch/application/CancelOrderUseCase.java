package com.example.cleanarch.application;

import com.example.cleanarch.domain.entities.Order;
import com.example.cleanarch.domain.exceptions.OrderNotFoundException;
import com.example.cleanarch.domain.interfaces.NotificationService;
import com.example.cleanarch.domain.interfaces.OrderRepository;

public class CancelOrderUseCase {
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public CancelOrderUseCase(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public Order execute(String orderId, String reason) {
        Order order = orderRepository.findById(orderId)
            .orElseThrow(() -> new OrderNotFoundException(orderId));

        order.cancel();
        Order savedOrder = orderRepository.save(order);
        notificationService.notifyOrderCancelled(order.getCustomerId(), orderId, reason);

        return savedOrder;
    }
}
