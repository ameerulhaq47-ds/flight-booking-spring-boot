package com.springboot.flightbooking.service;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.springboot.flightbooking.dao.BookingDao;
import com.springboot.flightbooking.dao.FlightDao;
import com.springboot.flightbooking.dto.ResponseStructure;
import com.springboot.flightbooking.entity.*;
import com.springboot.flightbooking.exception.IdNotFoundException;

@Service
public class BookingService {

    @Autowired
    private BookingDao bookingDao;

    @Autowired
    private FlightDao flightDao;

    public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
        ResponseStructure<Booking> response = new ResponseStructure<>();

        //Fetch flight
        Long flightId = booking.getFlight().getFlightId();
        Optional<Flight> flightOpt = flightDao.getFlightById(flightId);
        if (flightOpt.isEmpty()) {
            throw new IdNotFoundException("Flight with id " + flightId + " not found");
        }

        Flight flight = flightOpt.get();

        //Setup booking info
        booking.setFlight(flight);
        booking.setBookingDate(LocalDate.now());
        booking.setStatus(BookingStatus.PENDING);

        //Attach passengers
        if (booking.getPassengers() != null && !booking.getPassengers().isEmpty()) {
            booking.getPassengers().forEach(p -> p.setBooking(booking));
        }

        //Setup payment
        if (booking.getPayment() != null) {
            Payment payment = booking.getPayment();
            payment.setPaymentDate(LocalDate.now());
            payment.setBooking(booking);
            booking.setPayment(payment);
        }

        //️Save booking (cascades passengers + payment)
        Booking savedBooking = bookingDao.createBooking(booking);

        response.setStatusCode(HttpStatus.CREATED.value());
        response.setMessage("Booking created successfully");
        response.setData(savedBooking);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings() {
        List<Booking> bookings = bookingDao.getAllBookings();
        ResponseStructure<List<Booking>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("All bookings retrieved");
        response.setData(bookings);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<Booking>> getBookingById(Long id) {
        Booking booking = bookingDao.getBookingById(id)
                .orElseThrow(() -> new IdNotFoundException("Booking ID not found"));
        ResponseStructure<Booking> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Booking found");
        response.setData(booking);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Long flightId) {
        List<Booking> list = bookingDao.getBookingByFlightId(flightId);
        ResponseStructure<List<Booking>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Bookings for flight ID: " + flightId);
        response.setData(list);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDate date) {
        List<Booking> list = bookingDao.getBookingByDate(date);
        ResponseStructure<List<Booking>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Bookings for date: " + date);
        response.setData(list);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(BookingStatus status) {
        List<Booking> list = bookingDao.getBookingByStatus(status);
        ResponseStructure<List<Booking>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Bookings with status: " + status);
        response.setData(list);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(Long bookingId) {
        Booking booking = bookingDao.getBookingById(bookingId)
                .orElseThrow(() -> new IdNotFoundException("Booking not found"));
        ResponseStructure<List<Passenger>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Passengers for booking " + bookingId);
        response.setData(booking.getPassengers());
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<Payment>> getPaymentDetailsOfBooking(Long bookingId) {
        Booking booking = bookingDao.getBookingById(bookingId)
                .orElseThrow(() -> new IdNotFoundException("Booking not found"));
        ResponseStructure<Payment> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Payment details for booking " + bookingId);
        response.setData(booking.getPayment());
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(Long bookingId, BookingStatus status) {
        Booking booking = bookingDao.getBookingById(bookingId)
                .orElseThrow(() -> new IdNotFoundException("Booking not found"));
        booking.setStatus(status);
        Booking updated = bookingDao.createBooking(booking);

        ResponseStructure<Booking> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Booking status updated to " + status);
        response.setData(updated);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<String>> deleteBooking(Long bookingId) {
        bookingDao.getBookingById(bookingId)
                .orElseThrow(() -> new IdNotFoundException("Booking not found"));
        bookingDao.deleteBooking(bookingId);

        ResponseStructure<String> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Booking deleted successfully");
        response.setData("Deleted booking ID: " + bookingId);
        return ResponseEntity.ok(response);
    }

    public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(
            int pageNumber, int pageSize, String field) {
    	Page<Booking> bookingPage = bookingDao.getFlightsByPagingAndSorting(pageNumber, pageSize, field);
        ResponseStructure<Page<Booking>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Bookings with pagination and sorting");
        response.setData(bookingPage);
        return ResponseEntity.ok(response);
    }

}
