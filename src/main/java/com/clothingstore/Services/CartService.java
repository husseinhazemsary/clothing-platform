package com.clothingstore.services;

import com.clothingstore.models.CartItem;
import com.clothingstore.repositories.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    public List<CartItem> getCartItems() {
        return cartItemRepository.findAll();
    }

    public CartItem addCartItem(CartItem item) {
        return cartItemRepository.save(item);
    }

    public void removeCartItem(UUID id) {
        cartItemRepository.deleteById(id);
    }

    public Optional<CartItem> getCartItemById(UUID id) {
        return cartItemRepository.findById(id);
    }

    public void clearAll() {
        cartItemRepository.deleteAll();
    }
}
