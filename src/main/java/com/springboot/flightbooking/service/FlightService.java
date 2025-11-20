package com.springboot.flightbooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.springboot.flightbooking.dao.FlightDao;
import com.springboot.flightbooking.dto.ResponseStructure;
import com.springboot.flightbooking.entity.Flight;
import com.springboot.flightbooking.exception.IdNotFoundException;

@Service
public class FlightService {
	@Autowired
	private FlightDao flightDao;
	
	//add a flight
	public ResponseEntity<ResponseStructure<Flight>> addFlight(Flight flight){
			
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight record created successfully");
		response.setData(flightDao.addFlight(flight));
		return new ResponseEntity<>(response, HttpStatus.CREATED);
			
	}
	
	//get all flights
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(){
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setMessage("Flight record fetched successfully");
		response.setData(flightDao.getAllFlights());
		return new ResponseEntity<>(response, HttpStatus.FOUND);
	}
	
	//get flight by id
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(long id) {
	    ResponseStructure<Flight> response = new ResponseStructure<>();

	    Optional<Flight> optionalFlight = flightDao.getFlightById(id);

	    if (optionalFlight.isPresent()) {
	        response.setStatusCode(HttpStatus.FOUND.value());
	        response.setMessage("Flight with id: " + id + " fetched successfully");
	        response.setData(optionalFlight.get());
	        return new ResponseEntity<>(response, HttpStatus.FOUND);
	    } else {
	        throw new IdNotFoundException("Flight with id " + id + " not found");
	    }
	}
	
	//get flights by source and destination
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(String source, String destination) {
	    ResponseStructure<List<Flight>> response = new ResponseStructure<>();

	    List<Flight> flights = flightDao.getFlightsBySourceAndDestination(source, destination);

	    if (flights != null && !flights.isEmpty()) {
	        response.setStatusCode(HttpStatus.FOUND.value());
	        response.setMessage("Flights fetched successfully from " + source + " to " + destination);
	        response.setData(flights);
	        return new ResponseEntity<>(response, HttpStatus.FOUND);
	    } else {
	        throw new IdNotFoundException("No flights found from " + source + " to " + destination);
	    }
	}
	
    //get flights by airline
    public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(String airline) {
        List<Flight> flights = flightDao.getFlightsByAirline(airline);
        ResponseStructure<List<Flight>> response = new ResponseStructure<>();

        if (flights != null && !flights.isEmpty()) {
            response.setStatusCode(HttpStatus.FOUND.value());
            response.setMessage("Flights from airline: " + airline + " fetched successfully");
            response.setData(flights);
            return new ResponseEntity<>(response, HttpStatus.FOUND);
        } else {
            throw new IdNotFoundException("No flights found for airline: " + airline);
        }
    }
  
    //Update flight
    public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight) {
        ResponseStructure<Flight> response = new ResponseStructure<>();
        if (flight.getFlightId()!=null) {
            Optional<Flight> opt = flightDao.getFlightById(flight.getFlightId());
            if (opt.isPresent()) {
                Flight updated = flightDao.updateFlight(flight);
                response.setStatusCode(HttpStatus.OK.value());
                response.setMessage("Flight updated successfully!");
                response.setData(updated);
                return new ResponseEntity<>(response, HttpStatus.OK);
            }
            throw new IdNotFoundException("Id mismatch, please enter valid ID");
        }
        throw new IdNotFoundException("ID missing, please provide flight ID");
    }

    //Delete flight
    public ResponseEntity<ResponseStructure<String>> deleteFlight(long id) {
        Optional<Flight> opt = flightDao.getFlightById(id);
        ResponseStructure<String> response = new ResponseStructure<>();

        if (opt.isPresent()) {
        	flightDao.deleteFlightById(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Record Deleted Successfully");
        } else {
            throw new IdNotFoundException("Flight ID not found");
        }
        return new ResponseEntity<>(response, HttpStatus.OK);	
    }

    //pagination and sorting
    public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightsByPaginationAndSorting(int pageNumber, int pageSize, String sortBy) {
        Page<Flight> flightsPage = flightDao.getFlightsByPagingAndSorting(pageNumber, pageSize, sortBy);
        ResponseStructure<Page<Flight>> response = new ResponseStructure<>();
        response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flights fetched successfully with pagination and sorting");
        response.setData(flightsPage);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
	
	
}
