package com.clothingstore.models;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {
    private UUID id;
    private User user;
    private List<CartItem> items;
    private BigDecimal totalAmount;
    private LocalDateTime orderDate;
    private String status;
    private Payment payment;
    private String shippingAddress;
    
    public Order() {
        this.id = UUID.randomUUID();
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
        this.status = "PENDING";
    }
    
    public Order(User user, String shippingAddress) {
        this.id = UUID.randomUUID();
        this.user = user;
        this.items = new ArrayList<>();
        this.orderDate = LocalDateTime.now();
        this.status = "PENDING";
        this.shippingAddress = shippingAddress;
    }
    
    // Getters and Setters
    public UUID getId() { return id; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public List<CartItem> getItems() { return items; }
    public void setItems(List<CartItem> items) { 
        this.items = items;
        calculateTotal();
    }
    
    public BigDecimal getTotalAmount() { return totalAmount; }
    
    public LocalDateTime getOrderDate() { return orderDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }
    
    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }
    
    public void addItem(CartItem item) {
        this.items.add(item);
        calculateTotal();
    }
    
    private void calculateTotal() {
        this.totalAmount = items.stream()
            .map(CartItem::getSubtotal)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}