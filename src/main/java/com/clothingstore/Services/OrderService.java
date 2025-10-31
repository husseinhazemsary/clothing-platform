package com.clothingstore.services;

import com.clothingstore.models.Order;
import com.clothingstore.models.User;
import com.clothingstore.repositories.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // creating or updating an order
    public Order saveOrder(Order order) {
        return orderRepository.save(order);
    }

    // finding order by id
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // finding orders for a user
    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUserOrderByOrderDateDesc(user);
    }

    // filtering orders by status
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    // finding last 10 orders
    public List<Order> getRecentOrders() {
        return orderRepository.findTop10ByOrderByOrderDateDesc();
    }

    // total order revenue
    public BigDecimal getTotalRevenue() {
        return orderRepository.calculateTotalRevenue();
    }

    // deleting an order
    public void deleteOrder(Long id) {
        orderRepository.deleteById(id);
    }
}
