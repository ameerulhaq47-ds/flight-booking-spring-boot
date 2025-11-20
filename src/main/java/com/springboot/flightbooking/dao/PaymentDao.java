package com.springboot.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.springboot.flightbooking.entity.Payment;
import com.springboot.flightbooking.entity.PaymentMode;
import com.springboot.flightbooking.entity.PaymentStatus;
import com.springboot.flightbooking.repository.PaymentRepository;

@Repository
public class PaymentDao {
	
    @Autowired
    private PaymentRepository paymentRepository;

    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    public List<Payment> getPaymentByStatus(PaymentStatus status) {
        return paymentRepository.findByStatus(status);
    }

    public List<Payment> getPaymentWhereAmountIsGreaterThan(Double amount) {
        return paymentRepository.findByAmountGreaterThan(amount);
    }

    public List<Payment> getPaymentByModeOfTransaction(PaymentMode mode) {
        return paymentRepository.findByMode(mode);
    }
}
