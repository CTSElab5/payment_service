package com.example.payment2.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.payment2.model.Payment;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

  private int idCounter = 1;
  private final List<Payment> payments = new ArrayList<>();

  // GET /payments
  @GetMapping
  public List<Payment> getPayments() {
    return payments;
  }

  // POST /payments/process  body: { "orderId":1, "amount":1299.99, "method":"CARD" }
  @PostMapping("/process")
  public ResponseEntity<?> processPayment(@RequestBody Payment payment) {
    if (payment == null
        || payment.getOrderId() <= 0
        || payment.getAmount() <= 0
        || payment.getMethod() == null || payment.getMethod().isBlank()) {
      return ResponseEntity.badRequest().body(
          java.util.Map.of("error", "Invalid body. Expected: { orderId, amount, method }")
      );
    }

    Payment created = new Payment(
        idCounter++,
        payment.getOrderId(),
        payment.getAmount(),
        payment.getMethod(),
        "SUCCESS"
    );

    payments.add(created);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);
  }

  // GET /payments/{id}
  @GetMapping("/{id}")
  public ResponseEntity<?> getPayment(@PathVariable int id) {
    return payments.stream()
        .filter(p -> p.getId() == id)
        .findFirst()
        .<ResponseEntity<?>>map(ResponseEntity::ok)
        .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            java.util.Map.of("error", "Payment not found")
        ));
  }
}
