package com.flight.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flight.entity.Passenger;
import com.flight.serviceImpl.PassengerServiceImpl;

@RestController
@RequestMapping("/api/passengers")
public class PassengerController {

	@Autowired
	 private PassengerServiceImpl passengerService;
	
	@PostMapping
	public Passenger addPassenger(@RequestBody Passenger passenger) {
		return passengerService.addPassenger(passenger);
	}
	
	@GetMapping
	public List<Passenger> getAllPassengers(){
		return passengerService.getAllPassengers();
	}
	
	@GetMapping("/{id}")
	public Passenger getPassengerById(@PathVariable Long id) {
		return passengerService.getPassengerById(id);
	}
	
	@PutMapping("/{id}")
	public Passenger updatePassenger(@PathVariable Long id, @RequestBody Passenger passenger) {
		return passengerService.updatePassenger(id,passenger);
	}
	
}
