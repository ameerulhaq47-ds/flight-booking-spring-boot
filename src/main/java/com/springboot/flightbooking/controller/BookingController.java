package com.springboot.flightbooking.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.flightbooking.dto.ResponseStructure;
import com.springboot.flightbooking.entity.Booking;
import com.springboot.flightbooking.entity.BookingStatus;
import com.springboot.flightbooking.entity.Payment;
import com.springboot.flightbooking.entity.Passenger;
import com.springboot.flightbooking.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {
	@Autowired
	private BookingService bookingService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking){
		return bookingService.createBooking(booking);
	}

    @GetMapping
    public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Long id) {
        return bookingService.getBookingById(id);
    }

    @GetMapping("/flight/{flightId}")
    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Long flightId) {
        return bookingService.getBookingByFlightId(flightId);
    }

    @GetMapping("/date/{date}")
    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable String date) {
        return bookingService.getBookingByDate(LocalDate.parse(date));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable BookingStatus status) {
        return bookingService.getBookingByStatus(status);
    }

    @GetMapping("/{bookingId}/passengers")
    public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(@PathVariable Long bookingId) {
        return bookingService.getAllPassengersInABooking(bookingId);
    }

    @GetMapping("/{bookingId}/payment")
    public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsOfBooking(@PathVariable Long bookingId) {
        return bookingService.getPaymentDetailsOfBooking(bookingId);
    }

    @PutMapping("/{bookingId}/status/{status}")
    public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(
            @PathVariable Long bookingId, @PathVariable BookingStatus status) {
        return bookingService.updateBookingStatus(bookingId, status);
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<ResponseStructure<String>> deleteBooking(@PathVariable Long bookingId) {
        return bookingService.deleteBooking(bookingId);
    }

    @GetMapping("/page/{page}/{size}/{field}")
    public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(
            @PathVariable int page,
            @PathVariable int size,
            @PathVariable String field) {
        return bookingService.getBookingByPaginationAndSorting(page, size, field);
    }
}

