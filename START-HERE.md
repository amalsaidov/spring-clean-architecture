# 🚀 НАЧНИ ОТСЮДА - Spring Boot Clean Architecture

## 📍 Проект: `/Users/mac/IdeaProjects/clean/`

---

## ⚡ БЫСТРЫЙ СТАРТ

### 1. Запусти сервер
```bash
cd ~/IdeaProjects/clean
mvn spring-boot:run
```

Сервер запустится на: **http://localhost:8080**

### 2. Тестируй API

#### Создать заказ
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "customerId": "CUST-001",
    "items": {"LAPTOP-001": 1},
    "prices": {"LAPTOP-001": 999.99}
  }'
```

#### Получить заказ
```bash
curl http://localhost:8080/api/orders/ORD-00001
```

#### Список заказов
```bash
curl http://localhost:8080/api/orders
```

#### Отправить заказ
```bash
curl -X PUT http://localhost:8080/api/orders/ORD-00001/ship
```

---

## 🌐 РЕАЛЬНЫЕ HTTP ENDPOINTS

| Метод | Путь | Описание |
|-------|------|----------|
| **POST** | `/api/orders` | Создать заказ |
| **GET** | `/api/orders/{id}` | Получить заказ |
| **GET** | `/api/orders` | Список заказов |
| **PUT** | `/api/orders/{id}/ship` | Отправить заказ |
| **PUT** | `/api/orders/{id}/cancel` | Отменить заказ |

---

## 📂 СТРУКТУРА ПРОЕКТА

```
src/main/java/com/example/cleanarch/
├── CleanArchApplication.java          # Spring Boot App
├── domain/                             # DOMAIN LAYER
│   ├── entities/
│   │   ├── Order.java                  # Entity с business rules
│   │   ├── OrderItem.java
│   │   └── OrderStatus.java
│   ├── interfaces/
│   │   ├── OrderRepository.java        # Interface (порт)
│   │   └── NotificationService.java
│   └── exceptions/
│       └── OrderNotFoundException.java
├── application/                        # APPLICATION LAYER
│   ├── PlaceOrderUseCase.java          # Use case
│   ├── ShipOrderUseCase.java
│   └── CancelOrderUseCase.java
├── infrastructure/                     # INFRASTRUCTURE LAYER
│   ├── InMemoryOrderRepository.java    # Реализация
│   └── EmailNotificationService.java
└── presentation/                       # PRESENTATION LAYER
    └── OrderRestController.java        # @RestController
```

---

## 🔥 ЧТО ТЫ ПОЛУЧИЛ

✅ **Настоящий Spring Boot REST API**
- `@RestController`, `@PostMapping`, `@GetMapping`
- Реальные HTTP пути и методы
- JSON request/response

✅ **Clean Architecture**
- Domain без зависимостей
- Application с use cases
- Infrastructure с реализациями
- Presentation с контроллерами

✅ **SOLID Principles**
- Все 5 принципов применены
- Dependency Injection через `@Bean`

✅ **Production-Ready**
- HTTP status codes (200, 201, 400, 404, 500)
- Error handling
- DTO pattern
- Business rules в entities

---

## 🧪 ПОЛНОЕ ТЕСТИРОВАНИЕ

```bash
# Создать заказ
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId":"CUST-001","items":{"PROD-1":2},"prices":{"PROD-1":29.99}}'

# Получить заказ
curl http://localhost:8080/api/orders/ORD-00001

# Отправить
curl -X PUT http://localhost:8080/api/orders/ORD-00001/ship

# Список
curl http://localhost:8080/api/orders
```

---

## 📚 АРХИТЕКТУРА

### Clean Architecture Layers:

1. **Domain (Entities + Business Rules)**
   - `Order.java` - бизнес-логика заказа
   - `OrderRepository` - интерфейс (порт)
   - Никаких зависимостей от фреймворков!

2. **Application (Use Cases)**
   - `PlaceOrderUseCase` - создание заказа
   - `ShipOrderUseCase` - отправка заказа
   - Оркестрация бизнес-логики

3. **Infrastructure (Adapters)**
   - `InMemoryOrderRepository` - реализация хранилища
   - `EmailNotificationService` - отправка уведомлений
   - Детали реализации

4. **Presentation (Controllers)**
   - `OrderRestController` - REST API endpoints
   - HTTP, JSON, Spring MVC

---

## 🎯 SOLID PRINCIPLES

✅ **Single Responsibility** - каждый класс одна ответственность
✅ **Open/Closed** - расширяем через интерфейсы
✅ **Liskov Substitution** - любая реализация OrderRepository работает
✅ **Interface Segregation** - интерфейсы разделены по назначению
✅ **Dependency Inversion** - зависим от абстракций, не от реализаций

---

**Это НАСТОЯЩИЙ production-ready Spring Boot проект!** 🔥
