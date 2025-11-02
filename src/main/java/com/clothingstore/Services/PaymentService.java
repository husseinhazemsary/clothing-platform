package com.clothingstore.services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.clothingstore.models.Order;
import com.clothingstore.models.Payment;
import com.clothingstore.repositories.PaymentRepository;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    /** ✅ Create or update a payment */
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    /** ✅ Get payment by UUID */
    public Optional<Payment> getPaymentById(UUID id) {
        return paymentRepository.findById(id);
    }

    /** ✅ Get payment by order */
    public Optional<Payment> getPaymentByOrder(Order order) {
        return paymentRepository.findByOrder(order);
    }

    /** ✅ Get all payments for a specific user */
    public List<Payment> getPaymentsByUser(UUID userId) {
        return paymentRepository.findByUserId(userId);
    }

    /** ✅ Get all completed payments */
    public List<Payment> getCompletedPayments() {
        return paymentRepository.findByStatus("COMPLETED");
    }

    /** ✅ Get total amount of received payments */
    public BigDecimal getTotalPaymentsReceived() {
        return paymentRepository.calculateTotalPaymentsReceived();
    }

    /** ✅ Get pending payments older than a specific date */
    public List<Payment> getPendingPaymentsOlderThan(LocalDateTime date) {
        return paymentRepository.findPendingPaymentsOlderThan(date);
    }

    /** ✅ Delete a payment by UUID */
    public void deletePayment(UUID id) {
        paymentRepository.deleteById(id);
    }
}
