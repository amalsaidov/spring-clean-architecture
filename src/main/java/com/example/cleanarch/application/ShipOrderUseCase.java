package com.example.cleanarch.application;

import com.example.cleanarch.domain.entities.Order;
import com.example.cleanarch.domain.exceptions.OrderNotFoundException;
import com.example.cleanarch.domain.interfaces.NotificationService;
import com.example.cleanarch.domain.interfaces.OrderRepository;

public class ShipOrderUseCase {
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public ShipOrderUseCase(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public Order execute(String orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException(orderId));
        order.ship();
        Order savedOrder = orderRepository.save(order);
        notificationService.notifyOrderShipped(order.getCustomerId(), orderId);
        return savedOrder;
    }
}
