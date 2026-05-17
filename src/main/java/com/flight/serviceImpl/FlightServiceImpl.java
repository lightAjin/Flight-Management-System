package com.flight.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flight.entity.Flight;
import com.flight.repository.FlightRepository;
import com.flight.service.FlightService;

@Service
public class FlightServiceImpl implements FlightService {

	@Autowired
	private FlightRepository flightRepository;

	public Flight saveFlight(Flight flight) {
		return flightRepository.save(flight);
	}

	public List<Flight> getAllFlights() {
		return flightRepository.findAll();
	}

	public Flight getFlightById(Long id) {
		return flightRepository.findById(id).orElseThrow(() -> new RuntimeException("Flight not found"));
	}

	public void deleteFlight(Long id) {
		flightRepository.deleteById(id);
	}

	@Override
	public Flight updateFlight(Long id, Flight updatedFlight) {
		Flight existingFlight = flightRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Flight not found"));
		existingFlight.setFlightNumber(updatedFlight.getFlightNumber());

		existingFlight.setSource(updatedFlight.getSource());

		existingFlight.setDestination(updatedFlight.getDestination());

		existingFlight.setTotalSeats(updatedFlight.getTotalSeats());

		existingFlight.setAvailableSeats(updatedFlight.getAvailableSeats());

		return flightRepository.save(existingFlight);
	}

}
