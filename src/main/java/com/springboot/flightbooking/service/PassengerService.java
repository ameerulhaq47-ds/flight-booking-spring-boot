package com.springboot.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.springboot.flightbooking.dao.BookingDao;
import com.springboot.flightbooking.dao.PassengerDao;
import com.springboot.flightbooking.dto.ResponseStructure;
import com.springboot.flightbooking.entity.Booking;
import com.springboot.flightbooking.entity.Flight;
import com.springboot.flightbooking.entity.Passenger;
import com.springboot.flightbooking.exception.FlightFullException;
import com.springboot.flightbooking.exception.IdNotFoundException;
import com.springboot.flightbooking.exception.NoRecordAvailableException;
import com.springboot.flightbooking.exception.SeatAlreadyBookedException;

@Service
public class PassengerService {
    @Autowired
    private PassengerDao passengerDao;
    
    @Autowired
    private BookingDao bookingDao;

    //Add Passenger
    public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Long bookingId, Passenger passenger) {
        ResponseStructure<Passenger> structure = new ResponseStructure<>();

        //Fetch the booking
        Optional<Booking> optionalBooking = bookingDao.getBookingById(bookingId);
        if (optionalBooking.isEmpty()) {
            throw new IdNotFoundException("Booking not found with ID: "+bookingId);
        }

        Booking booking = optionalBooking.get();
        Flight flight = booking.getFlight();

        //Validate associated flight
        if (flight == null) {
            throw new IdNotFoundException("No flight associated with this booking ID: " + bookingId);
        }

        //Get all passengers already linked to this flight
        List<Passenger> existingPassengers = flight.getBookings()
                .stream()
                .flatMap(b -> b.getPassengers().stream())
                .toList();

        //Check if the seat is already booked for this flight
        boolean seatTaken = existingPassengers.stream()
                .anyMatch(p -> p.getSeatNumber().equals(passenger.getSeatNumber()));

        if (seatTaken) {
            throw new SeatAlreadyBookedException(
                    "Seat " + passenger.getSeatNumber() + " is already booked on this flight (" + flight.getFlightId() + ").");
        }
        
        if (passenger.getSeatNumber() > flight.getTotalSeats()) {
            throw new FlightFullException(
                "Invalid seat number! Flight " + flight.getFlightId() +
                " has only " + flight.getTotalSeats() + " seats."
            );
        }

        //Check for flight capacity (based on totalSeats in Flight)
        int currentPassengerCount = existingPassengers.size();
        if (flight.getTotalSeats() != null && currentPassengerCount >= flight.getTotalSeats()) {
            throw new FlightFullException("Cannot add passenger. Flight " + flight.getFlightId() + " is fully booked (" +
                    flight.getTotalSeats() + " seats).");
        }

        //Attach booking to passenger and save
        passenger.setBooking(booking);
        Passenger savedPassenger = passengerDao.addPassenger(passenger);

        //Construct response
        structure.setStatusCode(HttpStatus.CREATED.value());
        structure.setMessage("Passenger added successfully for booking ID: " + bookingId);
        structure.setData(savedPassenger);

        return new ResponseEntity<>(structure, HttpStatus.CREATED);
    }

    
    
    
//    public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Long bookingId, Passenger passenger) {
//        ResponseStructure<Passenger> structure = new ResponseStructure<>();
//
//        // Fetch the booking
//        Optional<Booking> optionalBooking = bookingDao.getBookingById(bookingId);
//        if (optionalBooking.isEmpty()) {
//            throw new IdNotFoundException("Booking not found with id: " + bookingId);
//        }
//
//        // Attach booking to passenger
//        passenger.setBooking(optionalBooking.get());
//
//        // Save passenger
//        Passenger savedPassenger = passengerDao.addPassenger(passenger);
//
//        structure.setStatusCode(HttpStatus.CREATED.value());
//        structure.setMessage("Passenger added successfully for booking ID: " + bookingId);
//        structure.setData(savedPassenger);
//
//        return new ResponseEntity<>(structure, HttpStatus.CREATED);
//    }

    //Get All Passengers
    public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengers() {
        List<Passenger> list = passengerDao.getAllPassengers();
        ResponseStructure<List<Passenger>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("All passengers retrieved");
        structure.setData(list);
        return ResponseEntity.ok(structure);
    }

    //Get Passenger by ID
    public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Long id) {
        Passenger passenger = passengerDao.getPassengerById(id)
                .orElseThrow(() -> new IdNotFoundException("Passenger not found with ID: " + id));

        ResponseStructure<Passenger> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Passenger found");
        structure.setData(passenger);
        return ResponseEntity.ok(structure);
    }

    //Update Passenger
    public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Long id, Passenger passenger) {
        Passenger existing = passengerDao.getPassengerById(id)
                .orElseThrow(() -> new IdNotFoundException("Passenger not found with ID: " + id));

        existing.setName(passenger.getName());
        existing.setAge(passenger.getAge());
        existing.setGender(passenger.getGender());
        existing.setContactNumber(passenger.getContactNumber());

        Passenger updated = passengerDao.updatePassenger(existing);

        ResponseStructure<Passenger> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Passenger updated successfully");
        structure.setData(updated);
        return ResponseEntity.ok(structure);
    }

    //Get Passenger by Contact Number
    public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(Long contactNumber) {
        List<Passenger> list = passengerDao.getPassengerByContactNumber(contactNumber);
        if(list.isEmpty()) {
        	throw new NoRecordAvailableException("No record available in Db with the contact number as "+contactNumber);
        }

        ResponseStructure<List<Passenger>> structure = new ResponseStructure<>();
        structure.setStatusCode(HttpStatus.OK.value());
        structure.setMessage("Passengers with contact number: " + contactNumber);
        structure.setData(list);
        return ResponseEntity.ok(structure);
    }
}
