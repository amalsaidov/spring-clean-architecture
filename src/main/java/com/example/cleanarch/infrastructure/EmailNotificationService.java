package com.example.cleanarch.infrastructure;

import com.example.cleanarch.domain.interfaces.NotificationService;

public class EmailNotificationService implements NotificationService {

    @Override
    public void notifyOrderConfirmed(String customerId, String orderId) {
        System.out.println("[EMAIL] To: customer-" + customerId + "@example.com");
        System.out.println("[EMAIL] Subject: Order Confirmed - " + orderId);
        System.out.println("[EMAIL] Your order has been confirmed!");
        System.out.println();
    }

    @Override
    public void notifyOrderShipped(String customerId, String orderId) {
        System.out.println("[EMAIL] To: customer-" + customerId + "@example.com");
        System.out.println("[EMAIL] Subject: Order Shipped - " + orderId);
        System.out.println("[EMAIL] Your order is on its way!");
        System.out.println();
    }

    @Override
    public void notifyOrderCancelled(String customerId, String orderId, String reason) {
        System.out.println("[EMAIL] To: customer-" + customerId + "@example.com");
        System.out.println("[EMAIL] Subject: Order Cancelled - " + orderId);
        System.out.println("[EMAIL] Your order has been cancelled. Reason: " + reason);
        System.out.println();
    }
}
