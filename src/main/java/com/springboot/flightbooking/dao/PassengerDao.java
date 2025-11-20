package com.springboot.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.springboot.flightbooking.entity.Passenger;
import com.springboot.flightbooking.repository.PassengerRepository;

@Repository
public class PassengerDao {
	
	@Autowired
	private PassengerRepository passengerRepository;

	// Add passenger
    public Passenger addPassenger(Passenger passenger) {
        return passengerRepository.save(passenger);
    }

    // Get all passengers
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }

    // Get passenger by ID
    public Optional<Passenger> getPassengerById(Long id) {
        return passengerRepository.findById(id);
    }

    // Update passenger
    public Passenger updatePassenger(Passenger passenger) {
        return passengerRepository.save(passenger);
    }

    // Get passengers by contact number
    public List<Passenger> getPassengerByContactNumber(Long contactNumber) {
        return passengerRepository.findByContactNumber(contactNumber);
    }

}
