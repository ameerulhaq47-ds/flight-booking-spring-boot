package com.springboot.flightbooking.repository;

import org.springframework.data.domain.Pageable; 
import org.springframework.data.domain.Page; 

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springboot.flightbooking.entity.Booking;
import com.springboot.flightbooking.entity.BookingStatus;

public interface BookingRepository extends JpaRepository<Booking, Long> {

	
    // 🔹 Get all bookings by flight ID
    List<Booking> findByFlight_FlightId(Long flightId);

    // 🔹 Get all bookings by booking date
    List<Booking> findByBookingDate(LocalDate bookingDate);

    // 🔹 Get all bookings by status
    List<Booking> findByStatus(BookingStatus status);

    // 🔹 For pagination & sorting (Spring Data built-in)
    Page<Booking> findAll(Pageable pageable);
}
