package com.flight.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flight.entity.Passenger;
import com.flight.repository.PassengerRepository;
import com.flight.service.PassengerService;

@Service
public class PassengerServiceImpl implements PassengerService{

	@Autowired
	private PassengerRepository passengerRepository;
	
	@Override
	public Passenger addPassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}

	@Override
	public List<Passenger> getAllPassengers() {
		return passengerRepository.findAll();
	}

	@Override
	public Passenger getPassengerById(Long id) {
		return passengerRepository.findById(id)
				.orElseThrow(()-> new RuntimeException ("Passenger not found"));
	}

	@Override
	public Passenger updatePassenger(Long id, Passenger updatedPassenger) {
	    Passenger existingPassenger =
	            passengerRepository.findById(id)
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Passenger Not Found"));
		existingPassenger.setName(updatedPassenger.getName());
		existingPassenger.setEmail(updatedPassenger.getEmail());
		return passengerRepository.save(existingPassenger);
	}

}
