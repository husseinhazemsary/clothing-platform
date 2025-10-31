package main.java.com.clothingstore.repositories;

import com.clothingstore.models.Payment;
import com.clothingstore.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {
    
    // Find payment by order ID
    Optional<Payment> findByOrderId(Long orderId);
    
    // Find payment by order
    Optional<Payment> findByOrder(Order order);
    
    // Find payment by transaction ID
    Optional<Payment> findByTransactionId(String transactionId);
    
    // Find all payments by user
    @Query("SELECT p FROM Payment p WHERE p.order.user.id = :userId")
    List<Payment> findByUserId(@Param("userId") Long userId);
    
    // Find payments by payment method
    List<Payment> findByPaymentMethod(String paymentMethod);
    
    // Find payments by status
    List<Payment> findByStatus(String status);
    
    // Find successful payments by user
    @Query("SELECT p FROM Payment p WHERE p.order.user.id = :userId AND p.status = 'COMPLETED'")
    List<Payment> findSuccessfulPaymentsByUserId(@Param("userId") Long userId);
    
    // Find payments by status and payment method
    List<Payment> findByStatusAndPaymentMethod(String status, String paymentMethod);
    
    // Find payments within date range
    List<Payment> findByPaymentDateBetween(LocalDateTime startDate, LocalDateTime endDate);
    
    // Find payments by amount greater than
    List<Payment> findByAmountGreaterThan(BigDecimal amount);
    
    // Find payments by amount less than
    List<Payment> findByAmountLessThan(BigDecimal amount);
    
    // Find payments by amount between
    List<Payment> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);
    
    // Count payments by status
    Long countByStatus(String status);
    
    // Count payments by payment method
    Long countByPaymentMethod(String paymentMethod);
    
    // Calculate total payments received
    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = 'COMPLETED'")
    BigDecimal calculateTotalPaymentsReceived();
    
    // Calculate total payments by method
    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.paymentMethod = :method AND p.status = 'COMPLETED'")
    BigDecimal calculateTotalByPaymentMethod(@Param("method") String method);
    
    // Find pending payments older than specific date
    @Query("SELECT p FROM Payment p WHERE p.status = 'PENDING' AND p.paymentDate < :date")
    List<Payment> findPendingPaymentsOlderThan(@Param("date") LocalDateTime date);
    
    // Find failed payments
    @Query("SELECT p FROM Payment p WHERE p.status = 'FAILED'")
    List<Payment> findFailedPayments();
    
    // Get payment statistics by method
    @Query("SELECT p.paymentMethod, COUNT(p), SUM(p.amount) FROM Payment p WHERE p.status = 'COMPLETED' GROUP BY p.paymentMethod")
    List<Object[]> getPaymentStatisticsByMethod();
    
    // Check if transaction ID exists
    boolean existsByTransactionId(String transactionId);
    
    // Find recent payments
    List<Payment> findTop10ByOrderByPaymentDateDesc();
}