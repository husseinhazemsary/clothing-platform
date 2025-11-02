package com.clothingstore.controllers;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.clothingstore.models.CartItem;
import com.clothingstore.models.Product;
import com.clothingstore.models.User;
import com.clothingstore.services.CartItemService;
import com.clothingstore.services.ProductService;
import com.clothingstore.services.UserService;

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

    // ➕ Add item to cart
    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(
            @RequestParam UUID userId,
            @RequestParam UUID productId,
            @RequestParam int quantity) {

        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productService.getProductById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        var existingItem = cartItemService.getCartItemByUserAndProduct(user, product);

        CartItem cartItem;
        if (existingItem.isPresent()) {
            cartItem = existingItem.get();
            cartItem.setQuantity(cartItem.getQuantity() + quantity);
        } else {
            cartItem = new CartItem(product, quantity);
            cartItem.setOrder(null); // Optional depending on logic
        }

        CartItem saved = cartItemService.saveCartItem(cartItem);
        return new ResponseEntity<>(saved, HttpStatus.OK);
    }

    // 🛒 Get user's cart
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CartItem>> getCartByUser(@PathVariable UUID userId) {
        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<CartItem> cartItems = cartItemService.getCartItemsByUser(user);
        return new ResponseEntity<>(cartItems, HttpStatus.OK);
    }

    // 🔁 Update cart item quantity
    @PutMapping("/update")
    public ResponseEntity<CartItem> updateCartItem(
            @RequestParam UUID userId,
            @RequestParam UUID productId,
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

    // ❌ Remove item from cart
    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeFromCart(
            @RequestParam UUID userId,
            @RequestParam UUID productId) {

        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Product product = productService.getProductById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        cartItemService.removeCartItem(user, product);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // 🧹 Clear entire cart
    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable UUID userId) {
        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        cartItemService.clearCart(user);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // 📊 Get cart summary
    @GetMapping("/summary/{userId}")
    public ResponseEntity<Map<String, Object>> getCartSummary(@PathVariable UUID userId) {
        User user = userService.getUserById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BigDecimal total = cartItemService.getCartTotal(user);
        Integer quantity = cartItemService.getTotalQuantity(user);

        Map<String, Object> summary = new HashMap<>();
        summary.put("totalAmount", total);
        summary.put("totalItems", quantity);

        return new ResponseEntity<>(summary, HttpStatus.OK);
    }
}
