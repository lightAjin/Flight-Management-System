package com.flight.service;

import java.util.List;

import com.flight.entity.Flight;

public interface FlightService {

	public Flight saveFlight(Flight flight);

	public List<Flight> getAllFlights();

	public Flight getFlightById(Long id);

	public void deleteFlight(Long id);

	public Flight updateFlight(Long id, Flight flight);
}
