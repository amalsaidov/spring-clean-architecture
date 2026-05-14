package com.example.cleanarch.application;

import com.example.cleanarch.domain.entities.Order;
import com.example.cleanarch.domain.interfaces.NotificationService;
import com.example.cleanarch.domain.interfaces.OrderRepository;

import java.math.BigDecimal;
import java.util.Map;

public class PlaceOrderUseCase {
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;

    public PlaceOrderUseCase(OrderRepository orderRepository, NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
    }

    public Order execute(String customerId, Map<String, Integer> items, Map<String, BigDecimal> prices) {
        Order order = new Order(customerId);

        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            String productId = entry.getKey();
            Integer quantity = entry.getValue();
            BigDecimal price = prices.get(productId);

            if (price == null) {
                throw new IllegalArgumentException("Price not found for product: " + productId);
            }

            order.addItem(productId, quantity, price);
        }

        order.confirm();
        Order savedOrder = orderRepository.save(order);
        notificationService.notifyOrderConfirmed(customerId, savedOrder.getId());

        return savedOrder;
    }
}
