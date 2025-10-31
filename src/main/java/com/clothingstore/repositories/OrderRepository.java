package main.java.com.clothingstore.repositories;

import com.clothingstore.models.Order;
import com.clothingstore.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    // Find all orders by user
    List<Order> findByUserIdOrderByOrderDateDesc(Long userId);
    
    // Find orders by user
    List<Order> findByUserOrderByOrderDateDesc(User user);
    
    // Find orders by status
    List<Order> findByStatus(String status);
    
    // Find orders by user and status
    List<Order> findByUserIdAndStatus(Long userId, String status);
    
    // Find orders by user object and status
    List<Order> findByUserAndStatus(User user, String status);
    
    // Find orders within date range
    List<Order> findByOrderDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    // Find user's orders within date range
    @Query("SELECT o FROM Order o WHERE o.user.id = :userId AND o.orderDate BETWEEN :startDate AND :endDate")
    List<Order> findUserOrdersBetweenDates(
        @Param("userId") Long userId,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    // Find orders by total amount greater than
    List<Order> findByTotalAmountGreaterThan(BigDecimal amount);
    
    // Find orders by total amount less than
    List<Order> findByTotalAmountLessThan(BigDecimal amount);
    
    // Find orders by total amount between
    List<Order> findByTotalAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);
    
    // Count orders by user
    Long countByUserId(Long userId);
    
    // Count orders by status
    Long countByStatus(String status);
    
    // Find recent orders 
    List<Order> findTop10ByOrderByOrderDateDesc();
    
    // Find user's recent orders
    @Query("SELECT o FROM Order o WHERE o.user.id = :userId ORDER BY o.orderDate DESC")
    List<Order> findRecentOrdersByUserId(@Param("userId") Long userId);
    
    // Calculate total revenue
    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.status = 'COMPLETED'")
    BigDecimal calculateTotalRevenue();
    
    // Calculate total revenue for a user
    @Query("SELECT SUM(o.totalAmount) FROM Order o WHERE o.user.id = :userId AND o.status = 'COMPLETED'")
    BigDecimal calculateUserTotalSpending(@Param("userId") Long userId);
    
    // Find orders by shipping address containing keyword
    @Query("SELECT o FROM Order o WHERE LOWER(o.shippingAddress) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Order> findByShippingAddressContaining(@Param("keyword") String keyword);
    
    // Find pending orders older than specific date
    @Query("SELECT o FROM Order o WHERE o.status = 'PENDING' AND o.orderDate < :date")
    List<Order> findPendingOrdersOlderThan(@Param("date") LocalDateTime date);
    
    // Get order statistics by status
    @Query("SELECT o.status, COUNT(o), SUM(o.totalAmount) FROM Order o GROUP BY o.status")
    List<Object[]> getOrderStatisticsByStatus();
    
    // Find orders without payment
    @Query("SELECT o FROM Order o WHERE o.payment IS NULL")
    List<Order> findOrdersWithoutPayment();
}