package com.globalbooks.orders;

import java.time.LocalDateTime;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.NotBlank;

/**
 * Order entity representing a book purchase order in the Global Books system.
 */
public class Order {
    private int orderId;

    @NotNull(message = "Customer ID is required")
    @Min(value = 1, message = "Customer ID must be positive")
    private int customerId;

    @NotNull(message = "Book ID is required")
    @Min(value = 1, message = "Book ID must be positive")
    private int bookId;

    @NotNull(message = "Quantity is required")
    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    @NotBlank(message = "Status is required")
    private String status;

    @Min(value = 0, message = "Total price cannot be negative")
    private double totalPrice;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Order() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Order(int orderId, int customerId, int bookId, int quantity, String status, double totalPrice) {
        this();
        this.orderId = orderId;
        this.customerId = customerId;
        this.bookId = bookId;
        this.quantity = quantity;
        this.status = status;
        this.totalPrice = totalPrice;
    }

    // Getters and setters
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
        this.updatedAt = LocalDateTime.now();
    }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
        this.updatedAt = LocalDateTime.now();
    }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) {
        this.bookId = bookId;
        this.updatedAt = LocalDateTime.now();
    }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        this.updatedAt = LocalDateTime.now();
    }

    public String getStatus() { return status; }
    public void setStatus(String status) {
        this.status = status;
        this.updatedAt = LocalDateTime.now();
    }

    public double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
        this.updatedAt = LocalDateTime.now();
    }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerId=" + customerId +
                ", bookId=" + bookId +
                ", quantity=" + quantity +
                ", status='" + status + '\'' +
                ", totalPrice=" + totalPrice +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}