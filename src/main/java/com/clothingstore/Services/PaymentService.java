package com.clothingstore.services;

import com.clothingstore.models.Payment;
import com.clothingstore.models.Order;
import com.clothingstore.repositories.PaymentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // creating or updating payment
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    // filtering orders by payment
    public Optional<Payment> getPaymentByOrder(Order order) {
        return paymentRepository.findByOrder(order);
    }

    // find payment by id
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    // finding user payment history
    public List<Payment> getPaymentsByUser(Long userId) {
        return paymentRepository.findByUserId(userId);
    }

    // finding completed payments
    public List<Payment> getCompletedPayments() {
        return paymentRepository.findByStatus("COMPLETED");
    }

    // total payments received
    public BigDecimal getTotalPaymentsReceived() {
        return paymentRepository.calculateTotalPaymentsReceived();
    }

    // pending payments older than a given date
    public List<Payment> getPendingPaymentsOlderThan(LocalDateTime date) {
        return paymentRepository.findPendingPaymentsOlderThan(date);
    }

    // deleting a payment
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}
