package com.example.cleanarch;

import com.example.cleanarch.application.*;
import com.example.cleanarch.domain.interfaces.NotificationService;
import com.example.cleanarch.domain.interfaces.OrderRepository;
import com.example.cleanarch.infrastructure.EmailNotificationService;
import com.example.cleanarch.infrastructure.InMemoryOrderRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CleanArchApplication {

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║   CLEAN ARCHITECTURE - SPRING BOOT REST API               ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        SpringApplication.run(CleanArchApplication.class, args);
    }

    // Infrastructure Beans
    @Bean
    public OrderRepository orderRepository() {
        return new InMemoryOrderRepository();
    }

    @Bean
    public NotificationService notificationService() {
        return new EmailNotificationService();
    }

    // Application Beans (Use Cases)
    @Bean
    public PlaceOrderUseCase placeOrderUseCase(
            OrderRepository orderRepository,
            NotificationService notificationService) {
        return new PlaceOrderUseCase(orderRepository, notificationService);
    }

    @Bean
    public GetOrderUseCase getOrderUseCase(OrderRepository orderRepository) {
        return new GetOrderUseCase(orderRepository);
    }

    @Bean
    public ListOrdersUseCase listOrdersUseCase(OrderRepository orderRepository) {
        return new ListOrdersUseCase(orderRepository);
    }

    @Bean
    public ShipOrderUseCase shipOrderUseCase(
            OrderRepository orderRepository,
            NotificationService notificationService) {
        return new ShipOrderUseCase(orderRepository, notificationService);
    }

    @Bean
    public CancelOrderUseCase cancelOrderUseCase(
            OrderRepository orderRepository,
            NotificationService notificationService) {
        return new CancelOrderUseCase(orderRepository, notificationService);
    }
}
