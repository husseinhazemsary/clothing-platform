package com.clothingstore.models;
// filepath: c:\Users\abdor\Downloads\clothing-platform\src\main\java\com\clothingstore\models\CartItem.java
import java.math.BigDecimal;
import java.util.UUID;

public class CartItem {
    private UUID id;
    private Product product;
    private int quantity;
    private BigDecimal subtotal;
    
    public CartItem() {
        this.id = UUID.randomUUID();
    }
    
    public CartItem(Product product, int quantity) {
        this.id = UUID.randomUUID();
        this.product = product;
        this.quantity = quantity;
        this.calculateSubtotal();
    }
    
    // Getters and Setters
    public UUID getId() { return id; }
    
    public Product getProduct() { return product; }
    public void setProduct(Product product) { 
        this.product = product;
        calculateSubtotal();
    }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { 
        this.quantity = quantity;
        calculateSubtotal();
    }
    
    public BigDecimal getSubtotal() { return subtotal; }
    
    private void calculateSubtotal() {
        if (product != null && quantity > 0) {
            this.subtotal = product.getPrice().multiply(BigDecimal.valueOf(quantity));
        } else {
            this.subtotal = BigDecimal.ZERO;
        }
    }
}