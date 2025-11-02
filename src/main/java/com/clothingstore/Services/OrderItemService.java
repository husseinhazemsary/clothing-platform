package com.clothingstore.services;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clothingstore.models.OrderItem;
import com.clothingstore.models.Product;
import com.clothingstore.repositories.OrderItemRepository;

@Service
@Transactional
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    /** ✅ Save or update an order item */
    public OrderItem saveOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
    }

    /** ✅ Get all order items for a specific product */
    public List<OrderItem> getOrderItemsByProduct(Product product) {
        return orderItemRepository.findByProduct(product);
    }

    /** ✅ Get total quantity sold for a product */
    public Long getTotalQuantitySoldByProduct(UUID productId) {
        return orderItemRepository.countTotalQuantitySoldByProduct(productId);
    }

    /** ✅ Get list of top-selling products (product + quantity sold) */
    public List<Object[]> getTopSellingProducts() {
        return orderItemRepository.findTopSellingProducts();
    }

    /** ✅ Get all distinct products that have ever been ordered */
    public List<Product> getAllOrderedProducts() {
        return orderItemRepository.findAllOrderedProducts();
    }
}
