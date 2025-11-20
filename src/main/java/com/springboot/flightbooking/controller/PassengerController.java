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
import com.springboot.flightbooking.entity.Passenger;
import com.springboot.flightbooking.service.PassengerService;

@RestController
@RequestMapping("/passenger")
public class PassengerController {

    @Autowired
    private PassengerService passengerService;

    @PostMapping("/booking/{booking_id}/passenger")
    public ResponseEntity<ResponseStructure<Passenger>> addPassenger(@PathVariable Long booking_id,@RequestBody Passenger passenger) {
        return passengerService.addPassenger(booking_id,passenger);
    }

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengers() {
        return passengerService.getAllPassengers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(@PathVariable Long id) {
        return passengerService.getPassengerById(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(
            @PathVariable Long id, @RequestBody Passenger passenger) {
        return passengerService.updatePassenger(id, passenger);
    }

    @GetMapping("/contact/{contactNumber}")
    public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(
            @PathVariable Long contactNumber) {
        return passengerService.getPassengerByContactNumber(contactNumber);
    }
}
