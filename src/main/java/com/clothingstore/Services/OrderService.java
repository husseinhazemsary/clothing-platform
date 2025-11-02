package com.clothingstore.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clothingstore.models.Order;
import com.clothingstore.models.User;
import com.clothingstore.repositories.OrderRepository;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /** ✅ Create or update an order */
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    /** ✅ Get order by UUID */
    public Optional<Order> getOrderById(UUID id) {
        return orderRepository.findById(id);
    }

    /** ✅ Get all orders for a specific user */
    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUserOrderByOrderDateDesc(user);
    }

    /** ✅ Get orders by status (e.g., “PENDING”, “COMPLETED”) */
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    /** ✅ Get user’s orders within a time range */
    public List<Order> getUserOrdersBetweenDates(User user, LocalDateTime startDate, LocalDateTime endDate) {
        return orderRepository.findUserOrdersBetweenDates(user.getId(), startDate, endDate);
    }

    /** ✅ Get the 10 most recent orders */
    public List<Order> getRecentOrders() {
        return orderRepository.findTop10ByOrderByOrderDateDesc();
    }

    /** ✅ Get total revenue from completed orders */
    public BigDecimal getTotalRevenue() {
        return orderRepository.calculateTotalRevenue();
    }

    /** ✅ Delete order by UUID */
    public void deleteOrder(UUID id) {
        orderRepository.deleteById(id);
    }
}
