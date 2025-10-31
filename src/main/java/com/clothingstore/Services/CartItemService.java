package com.clothingstore.services;

import com.clothingstore.models.CartItem;
import com.clothingstore.models.Product;
import com.clothingstore.models.User;
import com.clothingstore.repositories.CartItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    public CartItemService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    // adding or updating a cart item
    public CartItem saveCartItem(CartItem cartItem) {
        return cartItemRepository.save(cartItem);
    }

    // finding all cart items for a user
    public List<CartItem> getCartItemsByUser(User user) {
        return cartItemRepository.findByUser(user);
    }

    public Optional<CartItem> getCartItemByUserAndProduct(User user, Product product) {
        return cartItemRepository.findByUserAndProduct(user, product);
    }

    // deleting cart items
    public void removeCartItem(Long userId, Long productId) {
        cartItemRepository.deleteByUserIdAndProductId(userId, productId);
    }

    // clearing a user's cart
    public void clearCart(Long userId) {
        cartItemRepository.deleteByUserId(userId);
    }

    // getting cart total and quantity
    public BigDecimal getCartTotal(Long userId) {
        return cartItemRepository.calculateCartTotal(userId);
    }

    public Integer getTotalQuantity(Long userId) {
        return cartItemRepository.getTotalQuantityByUserId(userId);
    }

    // checking if cart item exists
    public boolean isProductInCart(Long userId, Long productId) {
        return cartItemRepository.existsByUserIdAndProductId(userId, productId);
    }
}
