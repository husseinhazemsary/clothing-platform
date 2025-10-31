package com.clothingstore.services;

import com.clothingstore.models.Order;
import com.clothingstore.models.Payment;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

@Service
public class PaymentService {

    // temporary storage
    private final Map<UUID, Payment> payments = new HashMap<>();

    // processing payment for new orders
    public Payment processPayment(Order order, String paymentMethod) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }

        if (order.getTotalAmount() == null || order.getTotalAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Invalid order total amount.");
        }

        Payment payment = new Payment(order, paymentMethod);
        payment.setTransactionId(UUID.randomUUID().toString()); // Simulate transaction ID
        payment.setStatus("COMPLETED"); // For simplicity; could be async in real systems
        payments.put(payment.getId(), payment);

        // Link payment back to the order
        order.setPayment(payment);
        order.setStatus("PAID");

        return payment;
    }

    /**
     * Get a payment by ID.
     */
    public Payment getPaymentById(UUID id) {
        Payment payment = payments.get(id);
        if (payment == null) {
            throw new NoSuchElementException("Payment not found with ID: " + id);
        }
        return payment;
    }

    /**
     * Get all payments in the system.
     */
    public List<Payment> getAllPayments() {
        return new ArrayList<>(payments.values());
    }

    /**
     * Update payment status manually (e.g., "PENDING" → "FAILED" or "COMPLETED").
     */
    public Payment updatePaymentStatus(UUID id, String status) {
        Payment payment = getPaymentById(id);
        payment.setStatus(status);
        return payment;
    }

    /**
     * Refund a payment (basic simulation).
     */
    public Payment refundPayment(UUID id) {
        Payment payment = getPaymentById(id);
        payment.setStatus("REFUNDED");
        return payment;
    }
}
