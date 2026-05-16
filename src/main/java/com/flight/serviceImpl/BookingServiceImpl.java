package com.flight.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.flight.dto.BookingRequestDTO;
import com.flight.entity.Booking;
import com.flight.entity.Flight;
import com.flight.entity.Passenger;
import com.flight.repository.BookingRepository;
import com.flight.repository.FlightRepository;
import com.flight.repository.PassengerRepository;
import com.flight.service.BookingService;

@Service
public class BookingServiceImpl implements BookingService {

	@Autowired
	private BookingRepository bookingRepository;

	@Autowired
	private FlightRepository flightRepository;

	@Autowired
	private PassengerRepository passengerRepository;

	@Override
	public String bookFlight(BookingRequestDTO dto) {
		try {
			Flight flight = flightRepository.findById(dto.getFlightId())
					.orElseThrow(() -> new RuntimeException("Flight Not Found"));

			Passenger passenger = passengerRepository.findById(dto.getPassengerId())
					.orElseThrow(() -> new RuntimeException("Passenger Not Found"));

			if (flight.getAvailableSeats() < dto.getSeatsBooked()) {
				return "Seats Not Availabel";
			}

			flight.setAvailableSeats(flight.getAvailableSeats() - dto.getSeatsBooked());

			flightRepository.save(flight);

			Booking booking = new Booking();
			booking.setFlight(flight);
			booking.setPassenger(passenger);
			booking.setSeatsBooked(dto.getSeatsBooked());

			bookingRepository.save(booking);

			return "Booking Successful";

		} catch (Exception e) {
			
			e.printStackTrace();
			return "Booking Unuccessful";		
		}

	}
}
