package com.clothingstore.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clothingstore.models.CartItem;
import com.clothingstore.models.Product;
import com.clothingstore.models.User;
import com.clothingstore.repositories.CartItemRepository;

@Service
@Transactional
public class CartItemService {

    private final CartItemRepository cartItemRepository;

    public CartItemService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    /** ✅ Add or update a cart item */
    public CartItem saveCartItem(CartItem cartItem) {
        return cartItemRepository.save(cartItem);
    }

    /** ✅ Retrieve all cart items for a specific user */
    public List<CartItem> getCartItemsByUser(User user) {
        return cartItemRepository.findByUser(user);
    }

    /** ✅ Retrieve a specific cart item for a given user and product */
    public Optional<CartItem> getCartItemByUserAndProduct(User user, Product product) {
        return cartItemRepository.findByUserAndProduct(user, product);
    }

    /** ✅ Remove a specific product from a user's cart */
    public void removeCartItem(User user, Product product) {
        cartItemRepository.findByUserAndProduct(user, product)
                .ifPresent(cartItemRepository::delete);
    }

    /** ✅ Remove all cart items for a specific user */
    public void clearCart(User user) {
        cartItemRepository.deleteByUser(user);
    }

    /** ✅ Calculate total cart value */
    public BigDecimal getCartTotal(User user) {
        BigDecimal total = cartItemRepository.calculateCartTotal(user);
        return total != null ? total : BigDecimal.ZERO;
    }

    /** ✅ Calculate total quantity of all items in a user’s cart */
    public Integer getTotalQuantity(User user) {
        Integer totalQty = cartItemRepository.getTotalQuantityByUser(user);
        return totalQty != null ? totalQty : 0;
    }

    /** ✅ Check if a product already exists in user's cart */
    public boolean isProductInCart(User user, Product product) {
        return cartItemRepository.findByUserAndProduct(user, product).isPresent();
    }
}
