package com.clothingstore.controllers;

import com.clothingstore.models.CartItem;
import com.clothingstore.models.Product;
import com.clothingstore.models.User;
import com.clothingstore.services.CartItemService;
import com.clothingstore.services.ProductService;
import com.clothingstore.services.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController {
    
    private final CartItemService cartItemService;
    private final UserService userService;
    private final ProductService productService;
    
    public CartController(CartItemService cartItemService, UserService userService, ProductService productService) {
        this.cartItemService = cartItemService;
        this.userService = userService;
        this.productService = productService;
    }
    
    // Add item to cart
    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam int quantity) {
        
        User user = userService.getUserById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productService.getProductById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        
        // Check if item already exists in cart
        var existingItem = cartItemService.getCartItemByUserAndProduct(user, product);
        
        if (existingItem.isPresent()) {
            CartItem cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
            CartItem updated = cartItemService.saveCartItem(cartItem);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } else {
            CartItem newItem = new CartItem(product, quantity);
            CartItem saved = cartItemService.saveCartItem(newItem);
            return new ResponseEntity<>(saved, HttpStatus.CREATED);
        }
    }
    
    // Get user's cart
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CartItem>> getCartByUser(@PathVariable Long userId) {
        User user = userService.getUserById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        List<CartItem> cartItems = cartItemService.getCartItemsByUser(user);
        return new ResponseEntity<>(cartItems, HttpStatus.OK);
    }
    
    // Update cart item quantity
    @PutMapping("/update")
    public ResponseEntity<CartItem> updateCartItem(
            @RequestParam Long userId,
            @RequestParam Long productId,
            @RequestParam int quantity) {
        
        User user = userService.getUserById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Product product = productService.getProductById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        
        CartItem cartItem = cartItemService.getCartItemByUserAndProduct(user, product)
            .orElseThrow(() -> new RuntimeException("Cart item not found"));
        
        cartItem.setQuantity(quantity);
        CartItem updated = cartItemService.saveCartItem(cartItem);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
    
    // Remove item from cart
    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeFromCart(
            @RequestParam Long userId,
            @RequestParam Long productId) {
        
        cartItemService.removeCartItem(userId, productId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    // Clear entire cart
    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartItemService.clearCart(userId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    // Get cart summary
    @GetMapping("/summary/{userId}")
    public ResponseEntity<Map<String, Object>> getCartSummary(@PathVariable Long userId) {
        BigDecimal total = cartItemService.getCartTotal(userId);
        Integer quantity = cartItemService.getTotalQuantity(userId);
        
        Map<String, Object> summary = new HashMap<>();
        summary.put("totalAmount", total);
        summary.put("totalItems", quantity);
        
        return new ResponseEntity<>(summary, HttpStatus.OK);
    }
}