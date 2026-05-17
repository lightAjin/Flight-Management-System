package com.flight.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flight.entity.Flight;
import com.flight.serviceImpl.FlightServiceImpl;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

	@Autowired
	private FlightServiceImpl flightService;

	@PostMapping
	public Flight addFlight(@RequestBody Flight flight) {
		return flightService.saveFlight(flight);
	}

	@GetMapping
	public List<Flight> getAllFlights() {
		return flightService.getAllFlights();
	}

	@GetMapping("/{id}")
	public Flight getFlight(@PathVariable Long id) {
		return flightService.getFlightById(id);
	}

	@DeleteMapping("/{id}")
	public String deleteFlight(@PathVariable Long id) {
		flightService.deleteFlight(id);
		return "Flight deleted successfully";
	}
	
	@PutMapping("/{id}")
	public Flight updateFlight(@PathVariable Long id,@RequestBody Flight flight) {
		return flightService.updateFlight(id,flight);
	}
}
