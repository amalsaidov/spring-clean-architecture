# Spring Boot Clean Architecture

Order management REST API demonstrating Clean Architecture with Spring Boot.

## Architecture

```
src/main/java/com/example/cleanarch/
├── domain/             # Entities, interfaces, exceptions — no framework dependencies
│   ├── entities/       # Order, OrderItem, OrderStatus
│   ├── interfaces/     # OrderRepository, NotificationService (ports)
│   └── exceptions/
├── application/        # Use cases — orchestrate domain logic
│   ├── PlaceOrderUseCase.java
│   ├── ShipOrderUseCase.java
│   ├── CancelOrderUseCase.java
│   ├── GetOrderUseCase.java
│   └── ListOrdersUseCase.java
├── infrastructure/     # Adapters — repository and notification implementations
│   ├── InMemoryOrderRepository.java
│   └── EmailNotificationService.java
└── presentation/       # REST controllers
    └── OrderRestController.java
```

## Endpoints

| Method | Path | Description |
|--------|------|-------------|
| POST | `/api/orders` | Create an order |
| GET | `/api/orders/{id}` | Get order by ID |
| GET | `/api/orders` | List all orders |
| PUT | `/api/orders/{id}/ship` | Ship an order |
| PUT | `/api/orders/{id}/cancel` | Cancel an order |

## Run

```bash
mvn spring-boot:run
```

Server starts on `http://localhost:8080`.

```bash
# Create an order
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId":"CUST-001","items":{"LAPTOP-001":1},"prices":{"LAPTOP-001":999.99}}'

# Get order
curl http://localhost:8080/api/orders/ORD-00001

# Ship order
curl -X PUT http://localhost:8080/api/orders/ORD-00001/ship
```

## Stack

- Java 17 + Spring Boot 2.7
- In-memory storage (no database — focus on architecture)
- Maven

## Key Principles

- **Domain layer** has zero framework dependencies
- **Use cases** own business logic, not controllers
- **Dependency Inversion** — domain defines interfaces, infrastructure implements them
- SOLID applied throughout
