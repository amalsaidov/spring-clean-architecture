package com.example.cleanarch.domain.interfaces;

public interface NotificationService {
    void notifyOrderConfirmed(String customerId, String orderId);
    void notifyOrderShipped(String customerId, String orderId);
    void notifyOrderCancelled(String customerId, String orderId, String reason);
}
