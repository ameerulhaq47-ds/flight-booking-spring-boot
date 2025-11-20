package com.springboot.flightbooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.springboot.flightbooking.entity.Flight;
import com.springboot.flightbooking.exception.NoRecordAvailableException;
import com.springboot.flightbooking.repository.FlightRepository;


@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepository flightRepository;
	
	//add flight
	public Flight addFlight(Flight flight) {
		return flightRepository.save(flight);
	}
	
	//get all flight
	public List<Flight> getAllFlights(){
		return flightRepository.findAll();
	}
	
	//get flight by id
	public Optional<Flight> getFlightById(long id) {
		return flightRepository.findById(id);
	}
	
	//get flight by source and destination
	public List<Flight> getFlightsBySourceAndDestination(String s,String d){
		return flightRepository.findBySourceAndDestination(s, d);
	}

    //get flights by airline
    public List<Flight> getFlightsByAirline(String airline) {
        return flightRepository.findByAirline(airline);
    }

    //update flight
    public Flight updateFlight(Flight flight) {
        return flightRepository.save(flight);
    }

    //delete flight
    public void deleteFlightById(long id) {
        flightRepository.deleteById(id);
    }

    //pagination and sorting
    public Page<Flight> getFlightsByPagingAndSorting(int pageNumber,int pageSize,String field){
		 Page<Flight> flight= flightRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
		 
		 if(!flight.isEmpty()){
			 return flight;
		 }else {
			 throw new NoRecordAvailableException("No record in DB");
		 }
	 }
}
