package com.clothingstore.models;

import java.math.BigDecimal;
import java.util.UUID;

public class OrderItem {
    private UUID id;
    private Order order;
    private Product product;
    private int quantity;
    private BigDecimal price;
    private BigDecimal subtotal;
    
    public OrderItem() {
        this.id = UUID.randomUUID();
    }
    
    public OrderItem(Order order, Product product, int quantity) {
        this.id = UUID.randomUUID();
        this.order = order;
        this.product = product;
        this.quantity = quantity;
        this.price = product.getPrice();
        calculateSubtotal();
    }
    
    // Getters and Setters
    public UUID getId() {
        return id;
    }
    
    public Order getOrder() {
        return order;
    }
    
    public void setOrder(Order order) {
        this.order = order;
    }
    
    public Product getProduct() {
        return product;
    }
    
    public void setProduct(Product product) {
        this.product = product;
        this.price = product.getPrice();
        calculateSubtotal();
    }
    
    public int getQuantity() {
        return quantity;
    }
    
    public void setQuantity(int quantity) {
        this.quantity = quantity;
        calculateSubtotal();
    }
    
    public BigDecimal getPrice() {
        return price;
    }
    
    public BigDecimal getSubtotal() {
        return subtotal;
    }
    
    private void calculateSubtotal() {
        if (price != null && quantity > 0) {
            this.subtotal = price.multiply(BigDecimal.valueOf(quantity));
        } else {
            this.subtotal = BigDecimal.ZERO;
        }
    }
}