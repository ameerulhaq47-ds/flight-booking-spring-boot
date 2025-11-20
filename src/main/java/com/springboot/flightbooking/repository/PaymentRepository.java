package com.springboot.flightbooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.flightbooking.entity.Payment;
import com.springboot.flightbooking.entity.PaymentMode;
import com.springboot.flightbooking.entity.PaymentStatus;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long>{

    List<Payment> findByStatus(PaymentStatus status);

    List<Payment> findByAmountGreaterThan(Double amount);

    List<Payment> findByMode(PaymentMode mode);
}
