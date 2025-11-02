package com.clothingstore.repositories;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.clothingstore.models.Order;
import com.clothingstore.models.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, UUID> {

    // ✅ Find payment by order ID
    Optional<Payment> findByOrderId(UUID orderId);

    // ✅ Find payment by order object
    Optional<Payment> findByOrder(Order order);

    // ✅ Find payment by transaction ID
    Optional<Payment> findByTransactionId(String transactionId);

    // ✅ Find all payments by user (via order.user.id)
    @Query("SELECT p FROM Payment p WHERE p.order.user.id = :userId")
    List<Payment> findByUserId(@Param("userId") UUID userId);

    // ✅ Find payments by method / status
    List<Payment> findByPaymentMethod(String paymentMethod);
    List<Payment> findByStatus(String status);
    List<Payment> findByStatusAndPaymentMethod(String status, String paymentMethod);

    // ✅ Successful payments by user
    @Query("SELECT p FROM Payment p WHERE p.order.user.id = :userId AND p.status = 'COMPLETED'")
    List<Payment> findSuccessfulPaymentsByUserId(@Param("userId") UUID userId);

    // ✅ Date range filters
    List<Payment> findByPaymentDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    // ✅ Amount filters
    List<Payment> findByAmountGreaterThan(BigDecimal amount);
    List<Payment> findByAmountLessThan(BigDecimal amount);
    List<Payment> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount);

    // ✅ Count by fields
    Long countByStatus(String status);
    Long countByPaymentMethod(String paymentMethod);

    // ✅ Financial summaries
    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.status = 'COMPLETED'")
    BigDecimal calculateTotalPaymentsReceived();

    @Query("SELECT SUM(p.amount) FROM Payment p WHERE p.paymentMethod = :method AND p.status = 'COMPLETED'")
    BigDecimal calculateTotalByPaymentMethod(@Param("method") String method);

    // ✅ Special cases
    @Query("SELECT p FROM Payment p WHERE p.status = 'PENDING' AND p.paymentDate < :date")
    List<Payment> findPendingPaymentsOlderThan(@Param("date") LocalDateTime date);

    @Query("SELECT p FROM Payment p WHERE p.status = 'FAILED'")
    List<Payment> findFailedPayments();

    // ✅ Group statistics
    @Query("""
        SELECT p.paymentMethod, COUNT(p), SUM(p.amount)
        FROM Payment p 
        WHERE p.status = 'COMPLETED'
        GROUP BY p.paymentMethod
    """)
    List<Object[]> getPaymentStatisticsByMethod();

    // ✅ Existence check + recents
    boolean existsByTransactionId(String transactionId);
    List<Payment> findTop10ByOrderByPaymentDateDesc();
}
