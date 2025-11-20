package com.springboot.flightbooking.dao;

import org.springframework.data.domain.Pageable; 
import org.springframework.data.domain.Page; 

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.springboot.flightbooking.entity.Booking;
import com.springboot.flightbooking.entity.BookingStatus;
import com.springboot.flightbooking.entity.Flight;
import com.springboot.flightbooking.exception.NoRecordAvailableException;
import com.springboot.flightbooking.repository.BookingRepository;

@Repository
public class BookingDao {
	@Autowired
	private BookingRepository bookingRepository;
	
	// Create booking
	public Booking createBooking(Booking booking) {
		return bookingRepository.save(booking);
	}
	
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    public List<Booking> getBookingByFlightId(Long flightId) {
        return bookingRepository.findByFlight_FlightId(flightId);
    }

    public List<Booking> getBookingByDate(LocalDate date) {
        return bookingRepository.findByBookingDate(date);
    }

    public List<Booking> getBookingByStatus(BookingStatus status) {
        return bookingRepository.findByStatus(status);
    }

    public Page<Booking> getBookingsByPage(Pageable pageable) {
        return bookingRepository.findAll(pageable);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
   
    public Page<Booking> getFlightsByPagingAndSorting(int pageNumber,int pageSize,String field){
		 Page<Booking> booking= bookingRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
		 
		 if(!booking.isEmpty()){
			 return booking;
		 }else {
			 throw new NoRecordAvailableException("No record in DB");
		 }
	 }

}
