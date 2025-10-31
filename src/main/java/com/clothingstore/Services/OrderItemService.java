package com.clothingstore.services;

import com.clothingstore.models.OrderItem;
import com.clothingstore.models.Product;
import com.clothingstore.repositories.OrderItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public OrderItem saveOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
    }

    public List<OrderItem> getOrderItemsByProduct(Product product) {
        return orderItemRepository.findByProduct(product);
    }

    public Long getTotalQuantitySoldByProduct(Long productId) {
        return orderItemRepository.countTotalQuantitySoldByProduct(productId);
    }

    public List<Object[]> getTopSellingProducts() {
        return orderItemRepository.findTopSellingProducts();
    }

    public List<Product> getAllOrderedProducts() {
        return orderItemRepository.findAllOrderedProducts();
    }
}
