package com.springboot.flightbooking.controller;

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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.flightbooking.dto.ResponseStructure;
import com.springboot.flightbooking.entity.Flight;
import com.springboot.flightbooking.service.FlightService;

@RestController
@RequestMapping("/flight")
public class FlightController {
	
	@Autowired
	private FlightService flightService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight){
		return flightService.addFlight(flight);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(){
		return flightService.getAllFlights();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable long id){
		return flightService.getFlightById(id);
	}
	
	@GetMapping("/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> grtFlightsBySourceAndDestination(@PathVariable String source,@PathVariable String destination){
		return flightService.getFlightsBySourceAndDestination(source,destination);
	}
	
    //get flights by airline
    @GetMapping("/airline/{airline}")
    public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(@PathVariable String airline) {
        return flightService.getFlightsByAirline(airline);
    }

    //update flight
    @PutMapping()
    public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight) {
        return flightService.updateFlight(flight);
    }

    //delete flight
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseStructure<String>> deleteFlight(@PathVariable long id) {
        return flightService.deleteFlight(id);
    }

    //get flights by pagination and sorting
    @GetMapping("/page/{page}/{size}/{field}")
    public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightsByPaginationAndSorting(
            @PathVariable int page,
            @PathVariable int size,
            @PathVariable String field) {
        return flightService.getFlightsByPaginationAndSorting(page, size, field);
    }
	
}
