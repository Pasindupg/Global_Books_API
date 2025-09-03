package com.globalbooks.orders;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.validation.annotation.Validated;
import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * REST Controller for managing orders in the Global Books system.
 * Provides endpoints for creating, retrieving, and managing book orders.
 */
@RestController
@RequestMapping("/orders")
@Validated
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    private static Map<Integer, Order> orders = new HashMap<>();
    private static int orderIdCounter = 1;

    @Autowired
    private RestTemplate restTemplate;

    /**
     * Create a new order
     * @param request Order creation request
     * @return Created order
     */
    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody OrderRequest request) {
        try {
            logger.info("Creating order for customer: {}, book: {}, quantity: {}",
                       request.getCustomerId(), request.getBookId(), request.getQuantity());

            // Get book price from catalog service
            double price = getBookPrice(request.getBookId());
            if (price <= 0) {
                logger.error("Invalid book ID: {}", request.getBookId());
                return ResponseEntity.badRequest().build();
            }

            double totalPrice = price * request.getQuantity();
            Order order = new Order(orderIdCounter++, request.getCustomerId(),
                                  request.getBookId(), request.getQuantity(),
                                  "created", totalPrice);

            orders.put(order.getOrderId(), order);
            logger.info("Order created successfully with ID: {}", order.getOrderId());

            return ResponseEntity.status(HttpStatus.CREATED).body(order);

        } catch (Exception e) {
            logger.error("Error creating order: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * Get order by ID
     * @param id Order ID
     * @return Order details
     */
    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrder(@PathVariable int id) {
        logger.info("Retrieving order with ID: {}", id);
        Order order = orders.get(id);
        if (order != null) {
            return ResponseEntity.ok(order);
        } else {
            logger.warn("Order not found with ID: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get all orders
     * @return List of all orders
     */
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        logger.info("Retrieving all orders");
        List<Order> orderList = orders.values().stream().collect(Collectors.toList());
        return ResponseEntity.ok(orderList);
    }

    /**
     * Update order status
     * @param id Order ID
     * @param status New status
     * @return Updated order
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable int id, @RequestParam String status) {
        logger.info("Updating order {} status to: {}", id, status);
        Order order = orders.get(id);
        if (order != null) {
            order.setStatus(status);
            return ResponseEntity.ok(order);
        } else {
            logger.warn("Order not found for status update: {}", id);
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get book price from catalog service
     * @param bookId Book ID
     * @return Book price
     */
    private double getBookPrice(int bookId) {
        try {
            // In a real implementation, this would call the catalog SOAP service
            // For now, return mock prices
            Map<Integer, Double> bookPrices = Map.of(
                1, 29.99,
                2, 39.99
            );
            return bookPrices.getOrDefault(bookId, 0.0);
        } catch (Exception e) {
            logger.error("Error getting book price: {}", e.getMessage());
            return 0.0;
        }
    }

    /**
     * Request DTO for order creation
     */
    public static class OrderRequest {
        @NotNull(message = "Customer ID is required")
        @Min(value = 1, message = "Customer ID must be positive")
        private int customerId;

        @NotNull(message = "Book ID is required")
        @Min(value = 1, message = "Book ID must be positive")
        private int bookId;

        @NotNull(message = "Quantity is required")
        @Min(value = 1, message = "Quantity must be at least 1")
        private int quantity;

        // Getters and setters
        public int getCustomerId() { return customerId; }
        public void setCustomerId(int customerId) { this.customerId = customerId; }

        public int getBookId() { return bookId; }
        public void setBookId(int bookId) { this.bookId = bookId; }

        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }
    }
}