package main.java.com.clothingstore.repositories;

import com.clothingstore.models.OrderItem;
import com.clothingstore.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    // Find order items by product
    List<OrderItem> findByProductId(Long productId);
    
    // Find order items by product
    List<OrderItem> findByProduct(Product product);
    
    // Find top-selling products
    @Query("SELECT oi.product, SUM(oi.quantity) as totalSold FROM OrderItem oi " +
           "GROUP BY oi.product ORDER BY totalSold DESC")
    List<Object[]> findTopSellingProducts();
    
    // Count total quantity sold for a product
    @Query("SELECT SUM(oi.quantity) FROM OrderItem oi WHERE oi.product.id = :productId")
    Long countTotalQuantitySoldByProduct(@Param("productId") Long productId);
    
    // Get all distinct products ordered
    @Query("SELECT DISTINCT oi.product FROM OrderItem oi")
    List<Product> findAllOrderedProducts();
}