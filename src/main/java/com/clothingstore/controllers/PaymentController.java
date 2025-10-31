package com.clothingstore.controllers;

import com.clothingstore.models.Payment;
import com.clothingstore.models.Order;
import com.clothingstore.services.PaymentService;
import com.clothingstore.services.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
    
    // Process new payment
    @PostMapping
    public ResponseEntity<Payment> processPayment(@RequestBody Payment payment) {
        Payment savedPayment = paymentService.savePayment(payment);
        return new ResponseEntity<>(savedPayment, HttpStatus.CREATED);
    }
    
    // Get payment by order ID
    @GetMapping("/order/{orderId}")
    public ResponseEntity<Payment> getPaymentByOrder(@PathVariable Long orderId) {
        Order order = orderService.getOrderById(orderId)
            .orElseThrow(() -> new RuntimeException("Order not found"));
        
        return paymentService.getPaymentByOrder(order)
            .map(payment -> new ResponseEntity<>(payment, HttpStatus.OK))
            .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // Get user's payment history
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Payment>> getUserPayments(@PathVariable Long userId) {
        List<Payment> payments = paymentService.getPaymentsByUser(userId);
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }
    
    // Get completed payments
    @GetMapping("/completed")
    public ResponseEntity<List<Payment>> getCompletedPayments() {
        List<Payment> payments = paymentService.getCompletedPayments();
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }
    
    // Update payment status
    @PatchMapping("/{id}/status")
    public ResponseEntity<Payment> updatePaymentStatus(
            @PathVariable Long id,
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
    
    // Get total payments received
    @GetMapping("/total")
    public ResponseEntity<BigDecimal> getTotalPaymentsReceived() {
        BigDecimal total = paymentService.getTotalPaymentsReceived();
        return new ResponseEntity<>(total, HttpStatus.OK);
    }
    
    // Get pending payments older than date
    @GetMapping("/pending")
    public ResponseEntity<List<Payment>> getPendingPayments(@RequestParam String date) {
        LocalDateTime dateTime = LocalDateTime.parse(date);
        List<Payment> payments = paymentService.getPendingPaymentsOlderThan(dateTime);
        return new ResponseEntity<>(payments, HttpStatus.OK);
    }
}