package com.springboot.flightbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.flightbooking.dto.ResponseStructure;
import com.springboot.flightbooking.entity.Payment;
import com.springboot.flightbooking.entity.PaymentMode;
import com.springboot.flightbooking.entity.PaymentStatus;
import com.springboot.flightbooking.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<ResponseStructure<Payment>> savePayment(@RequestBody Payment payment) {
        return paymentService.savePayment(payment);
    }

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments() {
        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<?> getPaymentByStatus(@PathVariable PaymentStatus status) {
        return paymentService.getPaymentByStatus(status);
    }

    @GetMapping("/greaterthan/{amount}")
    public ResponseEntity<?> getPaymentWhereAmountIsGreaterThan(@PathVariable Double amount) {
        return paymentService.getPaymentWhereAmountIsGreaterThan(amount);
    }

    @GetMapping("/mode/{mode}")
    public ResponseEntity<?> getPaymentByModeOfTransaction(@PathVariable PaymentMode mode) {
        return paymentService.getPaymentByModeOfTransaction(mode);
    }

    @PutMapping("/{id}/status/{newStatus}")
    public ResponseEntity<?> updatePaymentStatus(@PathVariable Long id, @PathVariable PaymentStatus newStatus) {
        return paymentService.updatePaymentStatus(id, newStatus);
    }
}
