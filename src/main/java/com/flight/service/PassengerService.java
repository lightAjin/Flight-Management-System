package com.flight.service;

import java.util.List;

import com.flight.entity.Passenger;

public interface PassengerService {

	public Passenger addPassenger(Passenger passenger);
	
	public List<Passenger> getAllPassengers();
	
	public Passenger getPassengerById(Long id);
	
	public Passenger updatePassenger(Long id,Passenger passenger);
}
