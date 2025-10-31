package com.clothingstore.services;

import com.clothingstore.models.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class OrderService {
    private final Map<UUID, Order> orders = new HashMap<>();

    // placing a new order
    public Order createOrder(User user, List<CartItem> items, String address) {
        if (items.isEmpty()) throw new IllegalArgumentException("Order can't be empty.");

        Order order = new Order(user, address);
        for (CartItem item : items) {
            order.addItem(item);
        }
        orders.put(order.getId(), order);
        user.addOrder(order);
        return order;
    }

    // getting order info by ID
    public Order getOrderById(UUID id) {
        Order order = orders.get(id);
        if (order == null) throw new NoSuchElementException("Order not found.");
        return order;
    }

    // getting all active orders
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    // updating an order status
    public void updateStatus(UUID id, String status) {
        Order order = getOrderById(id);
        order.setStatus(status);
    }

    // calculating a total order price
    public BigDecimal calculateTotal(UUID id) {
        Order order = getOrderById(id);
        return order.getItems().stream().map(CartItem::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
