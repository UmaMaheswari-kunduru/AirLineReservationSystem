package com.SarathTech.AirlineReservatoinSystems.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SarathTech.AirlineReservatoinSystems.dto.request.CreateBookingRequest;
import com.SarathTech.AirlineReservatoinSystems.model.Booking;
import com.SarathTech.AirlineReservatoinSystems.model.FlightSchedule;
import com.SarathTech.AirlineReservatoinSystems.model.Passenger;
import com.SarathTech.AirlineReservatoinSystems.repository.BookingRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.FlightScheduleRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.PassengerRepository;

@Service
public class BookingService {
	@Autowired private BookingRepository bookingRepository;
	@Autowired private PassengerRepository passengerRepository;
	@Autowired private FlightScheduleRepository flightScheduleRepository;

	public Booking createBooking(CreateBookingRequest req) throws ParseException {
		Passenger passenger = passengerRepository.findById(req.getPassengerId())
				.orElseThrow(() -> new IllegalArgumentException("Passenger not found: " + req.getPassengerId()));
		FlightSchedule schedule = flightScheduleRepository.findById(req.getScheduleId())
				.orElseThrow(() -> new IllegalArgumentException("Schedule not found: " + req.getScheduleId()));

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		sdf.setLenient(false);
		Date bookingDate = sdf.parse(req.getDate());

		Booking booking = new Booking();
		booking.setSeatId(req.getSeatId());
		booking.setDate(bookingDate);
		booking.setPassengerId(passenger.getPassengerId());
		booking.setScheduleId(schedule.getScheduleId());
		booking.setPaymentId(req.getPaymentId());
		// Set associations so they are present in the response
		booking.setPassenger(passenger);
		booking.setFlightSchedule(schedule);
		return bookingRepository.save(booking);
	}

	public List<Booking> getAll() {
		return bookingRepository.findAll();
	}
	
	// Get booking by seat ID with full details
	public Booking getBookingBySeatId(String seatId) {
		return bookingRepository.findById(seatId)
				.orElseThrow(() -> new IllegalArgumentException("Booking not found for seat: " + seatId));
	}
	
	// Get bookings by passenger ID
	public List<Booking> getBookingsByPassengerId(Integer passengerId) {
		List<Booking> allBookings = bookingRepository.findAll();
		return allBookings.stream()
				.filter(booking -> booking.getPassengerId().equals(passengerId))
				.collect(java.util.stream.Collectors.toList());
	}
	
	// Get bookings by schedule ID
	public List<Booking> getBookingsByScheduleId(String scheduleId) {
		List<Booking> allBookings = bookingRepository.findAll();
		return allBookings.stream()
				.filter(booking -> booking.getScheduleId().equals(scheduleId))
				.collect(java.util.stream.Collectors.toList());
	}
	
	// Get booking details with passenger and flight information
	public Booking getDetailedBooking(String seatId) {
		Booking booking = getBookingBySeatId(seatId);
		
		// Load passenger details
		Optional<Passenger> passenger = passengerRepository.findById(booking.getPassengerId());
		if (passenger.isPresent()) {
			booking.setPassenger(passenger.get());
		}
		
		// Load flight schedule details
		Optional<FlightSchedule> schedule = flightScheduleRepository.findById(booking.getScheduleId());
		if (schedule.isPresent()) {
			booking.setFlightSchedule(schedule.get());
		}
		
		return booking;
	}
	
	// Cancel a booking
	public String cancelBooking(String seatId) {
		Booking booking = getBookingBySeatId(seatId);
		
		// Check if flight is within cancellation window (24 hours before departure)
		FlightSchedule schedule = flightScheduleRepository.findById(booking.getScheduleId())
				.orElseThrow(() -> new IllegalArgumentException("Flight schedule not found"));
		
		Date currentDate = new Date();
		Date departureDate = schedule.getStartingDate();
		
		// Calculate time difference in milliseconds
		long timeDifference = departureDate.getTime() - currentDate.getTime();
		long hoursDifference = timeDifference / (1000 * 60 * 60);
		
		if (hoursDifference < 24) {
			throw new IllegalArgumentException("Cannot cancel ticket within 24 hours of departure. Time remaining: " + hoursDifference + " hours");
		}
		
		// Delete the booking
		bookingRepository.deleteById(seatId);
		
		return "Booking cancelled successfully. Refund will be processed within 5-7 business days.";
	}
	
	// Cancel a booking with reason
	public String cancelBookingWithReason(String seatId, String reason) {
		Booking booking = getBookingBySeatId(seatId);
		
		// Check if flight is within cancellation window (24 hours before departure)
		FlightSchedule schedule = flightScheduleRepository.findById(booking.getScheduleId())
				.orElseThrow(() -> new IllegalArgumentException("Flight schedule not found"));
		
		Date currentDate = new Date();
		Date departureDate = schedule.getStartingDate();
		
		// Calculate time difference in milliseconds
		long timeDifference = departureDate.getTime() - currentDate.getTime();
		long hoursDifference = timeDifference / (1000 * 60 * 60);
		
		if (hoursDifference < 24) {
			throw new IllegalArgumentException("Cannot cancel ticket within 24 hours of departure. Time remaining: " + hoursDifference + " hours");
		}
		
		// Log the cancellation reason (you can enhance this to store in a separate table)
		System.out.println("Ticket cancelled for seat " + seatId + " with reason: " + reason);
		
		// Delete the booking
		bookingRepository.deleteById(seatId);
		
		return "Booking cancelled successfully with reason: " + reason + ". Refund will be processed within 5-7 business days.";
	}
}
