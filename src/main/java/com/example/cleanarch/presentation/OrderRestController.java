package com.example.cleanarch.presentation;

import com.example.cleanarch.application.*;
import com.example.cleanarch.domain.entities.Order;
import com.example.cleanarch.domain.entities.OrderItem;
import com.example.cleanarch.domain.exceptions.OrderNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
public class OrderRestController {

    @Autowired
    private PlaceOrderUseCase placeOrderUseCase;

    @Autowired
    private GetOrderUseCase getOrderUseCase;

    @Autowired
    private ListOrdersUseCase listOrdersUseCase;

    @Autowired
    private ShipOrderUseCase shipOrderUseCase;

    @Autowired
    private CancelOrderUseCase cancelOrderUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse> createOrder(@RequestBody PlaceOrderRequest request) {
        try {
            Order order = placeOrderUseCase.execute(
                request.customerId,
                request.items,
                request.prices
            );

            OrderDTO dto = toDTO(order);
            return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Order created successfully", dto));

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Validation error: " + e.getMessage()));

        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Internal server error: " + e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse> getOrder(@PathVariable String id) {
        try {
            Order order = getOrderUseCase.execute(id);
            OrderDTO dto = toDTO(order);

            return ResponseEntity
                .ok(ApiResponse.success("Order found", dto));

        } catch (OrderNotFoundException e) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Order not found: " + id));

        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Internal server error: " + e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponse> listOrders(
            @RequestParam(required = false) String customerId) {

        try {
            List<Order> orders;

            if (customerId != null && !customerId.isEmpty()) {
                orders = listOrdersUseCase.execute(customerId);
            } else {
                orders = listOrdersUseCase.executeAll();
            }

            List<OrderDTO> dtos = new ArrayList<>();
            for (Order order : orders) {
                dtos.add(toDTO(order));
            }

            return ResponseEntity
                .ok(ApiResponse.success("Orders retrieved", dtos));

        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Internal server error: " + e.getMessage()));
        }
    }

    @PutMapping("/{id}/ship")
    public ResponseEntity<ApiResponse> shipOrder(@PathVariable String id) {
        try {
            Order order = shipOrderUseCase.execute(id);
            OrderDTO dto = toDTO(order);

            return ResponseEntity
                .ok(ApiResponse.success("Order shipped successfully", dto));

        } catch (OrderNotFoundException e) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Order not found: " + id));

        } catch (IllegalStateException e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Cannot ship order: " + e.getMessage()));

        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Internal server error: " + e.getMessage()));
        }
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse> cancelOrder(
            @PathVariable String id,
            @RequestBody(required = false) CancelOrderRequest request) {

        try {
            String reason = (request != null && request.reason != null)
                ? request.reason
                : "No reason provided";

            Order order = cancelOrderUseCase.execute(id, reason);
            OrderDTO dto = toDTO(order);

            return ResponseEntity
                .ok(ApiResponse.success("Order cancelled successfully", dto));

        } catch (OrderNotFoundException e) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error("Order not found: " + id));

        } catch (IllegalStateException e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ApiResponse.error("Cannot cancel order: " + e.getMessage()));

        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiResponse.error("Internal server error: " + e.getMessage()));
        }
    }

    private OrderDTO toDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.id = order.getId();
        dto.customerId = order.getCustomerId();
        dto.status = order.getStatus().toString();
        dto.totalAmount = order.getTotalAmount().toString();
        dto.itemCount = order.getItems().size();
        dto.createdAt = order.getCreatedAt().toString();

        dto.items = new ArrayList<>();
        for (OrderItem item : order.getItems()) {
            ItemDTO itemDTO = new ItemDTO();
            itemDTO.productId = item.getProductId();
            itemDTO.quantity = item.getQuantity();
            itemDTO.unitPrice = item.getUnitPrice().toString();
            itemDTO.subtotal = item.getSubtotal().toString();
            dto.items.add(itemDTO);
        }

        return dto;
    }

    // DTOs
    public static class PlaceOrderRequest {
        public String customerId;
        public Map<String, Integer> items;
        public Map<String, BigDecimal> prices;
    }
    {
        customerId: 123
        items: [
                "123ip": 4
                ]
        prices: [
                "123ip": 100
                ]
    }

    public static class CancelOrderRequest {
        public String reason;
    }

    public static class OrderDTO {
        public String id;
        public String customerId;
        public String status;
        public String totalAmount;
        public int itemCount;
        public String createdAt;
        public List<ItemDTO> items;
    }

    public static class ItemDTO {
        public String productId;
        public int quantity;
        public String unitPrice;
        public String subtotal;
    }

    public static class ApiResponse {
        public boolean success;
        public String message;
        public Object data;
        public long timestamp;

        public ApiResponse(boolean success, String message, Object data) {
            this.success = success;
            this.message = message;
            this.data = data;
            this.timestamp = System.currentTimeMillis();
        }

        public static ApiResponse success(String message, Object data) {
            return new ApiResponse(true, message, data);
        }

        public static ApiResponse error(String message) {
            return new ApiResponse(false, message, null);
        }
    }
}
