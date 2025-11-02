package com.clothingstore.repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.clothingstore.models.CartItem;
import com.clothingstore.models.Order;
import com.clothingstore.models.Product;
import com.clothingstore.models.User;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, UUID> {

    // ✅ Find all cart items belonging to an order
    List<CartItem> findByOrder(Order order);

    // ✅ Find cart items by user through order.user
    @Query("SELECT c FROM CartItem c WHERE c.order.user = :user")
    List<CartItem> findByUser(@Param("user") User user);

    // ✅ Find a specific product in a user’s cart (via order.user)
    @Query("SELECT c FROM CartItem c WHERE c.order.user = :user AND c.product = :product")
    Optional<CartItem> findByUserAndProduct(@Param("user") User user, @Param("product") Product product);

    // ✅ Delete all cart items for a given user
    @Modifying
    @Transactional
    @Query("DELETE FROM CartItem c WHERE c.order.user = :user")
    void deleteByUser(@Param("user") User user);

    // ✅ Count total items in a user's cart
    @Query("SELECT COUNT(c) FROM CartItem c WHERE c.order.user = :user")
    Long countByUser(@Param("user") User user);

    // ✅ Calculate total cart value for a user
    @Query("SELECT SUM(c.subtotal) FROM CartItem c WHERE c.order.user = :user")
    BigDecimal calculateCartTotal(@Param("user") User user);

    // ✅ Total quantity of all items in a user’s cart
    @Query("SELECT SUM(c.quantity) FROM CartItem c WHERE c.order.user = :user")
    Integer getTotalQuantityByUser(@Param("user") User user);

    // ✅ Find cart items where quantity exceeds stock
    @Query("SELECT c FROM CartItem c WHERE c.quantity > c.product.stockQuantity")
    List<CartItem> findItemsExceedingStock();

    // ✅ Find user's cart items with low stock
    @Query("SELECT c FROM CartItem c WHERE c.order.user = :user AND c.product.stockQuantity < :threshold")
    List<CartItem> findLowStockItemsByUser(@Param("user") User user, @Param("threshold") Integer threshold);
}
