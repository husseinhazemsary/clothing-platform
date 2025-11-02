package com.clothingstore.repositories;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.clothingstore.models.OrderItem;
import com.clothingstore.models.Product;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, UUID> {

    // ✅ Find order items by product (UUID-based)
    List<OrderItem> findByProductId(UUID productId);

    // ✅ Find order items by product entity
    List<OrderItem> findByProduct(Product product);

    // ✅ Find top-selling products
    @Query("""
        SELECT oi.product, SUM(oi.quantity) AS totalSold
        FROM OrderItem oi
        GROUP BY oi.product
        ORDER BY totalSold DESC
    """)
    List<Object[]> findTopSellingProducts();

    // ✅ Count total quantity sold for a product
    @Query("SELECT SUM(oi.quantity) FROM OrderItem oi WHERE oi.product.id = :productId")
    Long countTotalQuantitySoldByProduct(@Param("productId") UUID productId);

    // ✅ Get all distinct products ordered
    @Query("SELECT DISTINCT oi.product FROM OrderItem oi")
    List<Product> findAllOrderedProducts();
}
