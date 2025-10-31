package main.java.com.clothingstore.repositories;

import com.clothingstore.models.CartItem;
import com.clothingstore.models.User;
import com.clothingstore.models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    // Find all cart items for a user
    List<CartItem> findByUserId(Long userId);
    
    // Find cart items by user 
    List<CartItem> findByUser(User user);
    
    // Find specific product in user's cart
    Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);
    
    // Find cart item by user and product objects
    Optional<CartItem> findByUserAndProduct(User user, Product product);
    
    // Delete all cart items for a user 
    void deleteByUserId(Long userId);
    
    // Delete by user object
    void deleteByUser(User user);
    
    // Delete specific product from user's cart
    void deleteByUserIdAndProductId(Long userId, Long productId);
    
    // Count total items in user's cart
    Long countByUserId(Long userId);
    
    // Count items by user object
    Long countByUser(User user);
    
    // Check if product exists in user's cart
    boolean existsByUserIdAndProductId(Long userId, Long productId);
    
    // Calculate total cart value for a user
    @Query("SELECT SUM(c.subtotal) FROM CartItem c WHERE c.user.id = :userId")
    BigDecimal calculateCartTotal(@Param("userId") Long userId);
    
    // Get total quantity of all items in cart
    @Query("SELECT SUM(c.quantity) FROM CartItem c WHERE c.user.id = :userId")
    Integer getTotalQuantityByUserId(@Param("userId") Long userId);
    
    // Find cart items by product 
    List<CartItem> findByProductId(Long productId);
    
    // Find cart items where quantity exceeds product stock
    @Query("SELECT c FROM CartItem c WHERE c.quantity > c.product.stockQuantity")
    List<CartItem> findItemsExceedingStock();
    
    // Find user's cart items with low stock products
    @Query("SELECT c FROM CartItem c WHERE c.user.id = :userId AND c.product.stockQuantity < :threshold")
    List<CartItem> findLowStockItemsByUserId(@Param("userId") Long userId, @Param("threshold") Integer threshold);
}