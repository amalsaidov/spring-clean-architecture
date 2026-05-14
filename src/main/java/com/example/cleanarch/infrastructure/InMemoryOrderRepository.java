package com.example.cleanarch.infrastructure;

import com.example.cleanarch.domain.entities.Order;
import com.example.cleanarch.domain.interfaces.OrderRepository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order> storage = new ConcurrentHashMap<>();
    private int nextId = 1;

    @Override
    public Order save(Order order) {
        if (order.getId() == null) {
            order.setId("ORD-" + String.format("%05d", nextId++));
        }
        storage.put(order.getId(), order);
        System.out.println("[DB] Saved order: " + order.getId());
        return order;
    }

    @Override
    public Optional<Order> findById(String orderId) {
        System.out.println("[DB] Finding order: " + orderId);
        return Optional.ofNullable(storage.get(orderId));
    }

    @Override
    public List<Order> findByCustomerId(String customerId) {
        System.out.println("[DB] Finding orders for customer: " + customerId);
        return storage.values().stream()
            .filter(order -> order.getCustomerId().equals(customerId))
            .collect(Collectors.toList());
    }

    @Override
    public List<Order> findAll() {
        System.out.println("[DB] Finding all orders");
        return new ArrayList<>(storage.values());
    }

    @Override
    public void delete(String orderId) {
        storage.remove(orderId);
        System.out.println("[DB] Deleted order: " + orderId);
    }
}
