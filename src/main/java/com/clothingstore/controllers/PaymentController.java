package com.clothingstore.controllers;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.clothingstore.models.Order;
import com.clothingstore.models.Payment;
import com.clothingstore.services.OrderService;
import com.clothingstore.services.PaymentService;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;
    private final OrderService orderService;

    public PaymentController(PaymentService paymentService, OrderService orderService) {
        this.paymentService = paymentService;
        this.orderService = orderService;
    }

    // 💳 Process a new payment
    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestBody Payment payment) {
        if (payment.getOrder() == null) {
            throw new RuntimeException("Payment must be linked to an order");
        }

        // Fetch order and verify existence
        Order order = orderService.getOrderById(payment.getOrder().getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Set payment details based on order
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setStatus("COMPLETED");
        order.setStatus("COMPLETED");

        // Save payment and update order
        Payment savedPayment = paymentService.savePayment(payment);
        orderService.saveOrder(order);

        return new ResponseEntity<>(savedPayment, HttpStatus.CREATED);
    }

    // 🔍 Get payment by ID
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable UUID id) {
        return paymentService.getPaymentById(id)
                .map(payment -> new ResponseEntity<>(payment, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 🔍 Get payment by order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<Payment> getPaymentByOrder(@PathVariable UUID orderId) {
        Order order = orderService.getOrderById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return paymentService.getPaymentByOrder(order)
                .map(payment -> new ResponseEntity<>(payment, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // 👤 Get user's payment history
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Payment>> getUserPayments(@PathVariable UUID userId) {
        List<Payment> payments = paymentService.getPaymentsByUser(userId);
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }

    // ✅ Get all completed payments
    @GetMapping("/completed")
    public ResponseEntity<List<Payment>> getCompletedPayments() {
        List<Payment> payments = paymentService.getCompletedPayments();
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }

    // 🔁 Update payment status manually (admin)
    @PatchMapping("/{id}/status")
    public ResponseEntity<Payment> updatePaymentStatus(
            @PathVariable UUID id,
            @RequestParam String status,
            @RequestParam(required = false) String transactionId) {

        Payment payment = paymentService.getPaymentById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(status);
        if (transactionId != null) {
            payment.setTransactionId(transactionId);
        }

        Payment updated = paymentService.savePayment(payment);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // 💰 Get total payments received
    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalPaymentsReceived() {
        BigDecimal total = paymentService.getTotalPaymentsReceived();
        return new ResponseEntity<>(total, HttpStatus.OK);
    }

    // ⏳ Get pending payments older than a specific date
    @GetMapping("/pending")
    public ResponseEntity<List<Payment>> getPendingPayments(@RequestParam String date) {
        LocalDateTime dateTime = LocalDateTime.parse(date);
        List<Payment> payments = paymentService.getPendingPaymentsOlderThan(dateTime);
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }
}
