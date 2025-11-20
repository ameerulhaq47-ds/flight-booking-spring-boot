package com.springboot.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.springboot.flightbooking.dao.PaymentDao;
import com.springboot.flightbooking.dto.ResponseStructure;
import com.springboot.flightbooking.entity.Payment;
import com.springboot.flightbooking.entity.PaymentMode;
import com.springboot.flightbooking.entity.PaymentStatus;
import com.springboot.flightbooking.exception.IdNotFoundException;
import com.springboot.flightbooking.exception.NoRecordAvailableException;

@Service
public class PaymentService {
	
    @Autowired
    private PaymentDao paymentDao;

    public ResponseEntity<ResponseStructure<Payment>> savePayment(Payment payment) {
        payment.setPaymentDate(java.time.LocalDate.now());
        Payment savedPayment = paymentDao.savePayment(payment);

        ResponseStructure<Payment> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Payment saved successfully");
        structure.setData(savedPayment);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }

    public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayments() {
        List<Payment> payments = paymentDao.getAllPayments();

        ResponseStructure<List<Payment>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("All payments fetched successfully");
        structure.setData(payments);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Long id) {
        Optional<Payment> optional = paymentDao.getPaymentById(id);

        if (optional.isEmpty()) {
            throw new IdNotFoundException("Payment not found with ID: " + id);
        }

        ResponseStructure<Payment> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Payment found successfully");
        structure.setData(optional.get());

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(PaymentStatus status) {
        List<Payment> list = paymentDao.getPaymentByStatus(status);
        if(list.isEmpty()) {
        	throw new NoRecordAvailableException("No record available in Db with the status "+status);
        }
        ResponseStructure<List<Payment>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Payments fetched by status successfully");
        structure.setData(list);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountIsGreaterThan(Double amount) {
        List<Payment> list = paymentDao.getPaymentWhereAmountIsGreaterThan(amount);
        if(list.isEmpty()) {
        	throw new NoRecordAvailableException("No record available in the Db with amount greater than "+amount);
        }

        ResponseStructure<List<Payment>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Payments fetched with amount greater than " + amount);
        structure.setData(list);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(PaymentMode mode) {
        List<Payment> list = paymentDao.getPaymentByModeOfTransaction(mode);
        if(list.isEmpty()) {
        	throw new NoRecordAvailableException("No record available in the Db with the payment mode as "+mode);
        }

        ResponseStructure<List<Payment>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Payments fetched by mode successfully");
        structure.setData(list);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }

    public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Long id, PaymentStatus newStatus) {
        Optional<Payment> optional = paymentDao.getPaymentById(id);
        if (optional.isEmpty()) {
            throw new IdNotFoundException("Payment not found with ID: " + id);
        }

        Payment payment = optional.get();
        payment.setStatus(newStatus);
        paymentDao.savePayment(payment);

        ResponseStructure<Payment> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Payment status updated successfully");
        structure.setData(payment);

        return new ResponseEntity<>(structure, HttpStatus.OK);
    }
}
