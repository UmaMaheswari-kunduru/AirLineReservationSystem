package com.SarathTech.AirlineReservatoinSystems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SarathTech.AirlineReservatoinSystems.dto.request.CreateBookingRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.FlightRescheduleRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.CancelTicketRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.response.MessageResponse;
import com.SarathTech.AirlineReservatoinSystems.model.Booking;
import com.SarathTech.AirlineReservatoinSystems.service.BookingService;
import com.SarathTech.AirlineReservatoinSystems.service.FlightService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {
	@Autowired private BookingService bookingService;
	@Autowired private FlightService flightService;

	@PostMapping("/create")
	public ResponseEntity<Booking> createBooking(@RequestBody CreateBookingRequest req) {
		try {
			Booking booking = bookingService.createBooking(req);
			return ResponseEntity.ok(booking);
		} catch (Exception e) {
			return ResponseEntity.badRequest().build();
		}
	}

	@GetMapping("/all")
	public ResponseEntity<List<Booking>> getAllBookings() {
		List<Booking> bookings = bookingService.getAll();
		return ResponseEntity.ok(bookings);
	}
	
	// Get detailed booking by seat ID
	@GetMapping("/details/{seatId}")
	public ResponseEntity<Booking> getBookingDetails(@PathVariable String seatId) {
		try {
			Booking booking = bookingService.getDetailedBooking(seatId);
			return ResponseEntity.ok(booking);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	// Get booking by seat ID (basic info)
	@GetMapping("/{seatId}")
	public ResponseEntity<Booking> getBookingBySeatId(@PathVariable String seatId) {
		try {
			Booking booking = bookingService.getBookingBySeatId(seatId);
			return ResponseEntity.ok(booking);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	// Get all bookings for a specific passenger
	@GetMapping("/passenger/{passengerId}")
	public ResponseEntity<List<Booking>> getBookingsByPassengerId(@PathVariable Integer passengerId) {
		try {
			List<Booking> bookings = bookingService.getBookingsByPassengerId(passengerId);
			return ResponseEntity.ok(bookings);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	// Get all bookings for a specific flight schedule
	@GetMapping("/schedule/{scheduleId}")
	public ResponseEntity<List<Booking>> getBookingsByScheduleId(@PathVariable String scheduleId) {
		try {
			List<Booking> bookings = bookingService.getBookingsByScheduleId(scheduleId);
			return ResponseEntity.ok(bookings);
		} catch (Exception e) {
			return ResponseEntity.internalServerError().build();
		}
	}
	
	// Passenger reschedules their own flight
	@PutMapping("/{seatId}/reschedule")
	public ResponseEntity<MessageResponse> reschedulePassengerFlight(@PathVariable String seatId, 
																  @RequestBody FlightRescheduleRequest request) {
		try {
			// First, get the booking to verify it exists and get the schedule ID
			Booking booking = bookingService.getBookingBySeatId(seatId);
			if (booking == null) {
				return ResponseEntity.status(404).body(new MessageResponse("Booking not found with seat ID: " + seatId));
			}
			
			// Use the schedule ID from the booking to reschedule the flight
			String scheduleId = booking.getScheduleId();
			String result = flightService.rescheduleFlight(scheduleId, request);
			
			return ResponseEntity.ok(new MessageResponse("Flight rescheduled successfully for seat " + seatId + ": " + result));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(new MessageResponse("Invalid request: " + e.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.status(500).body(new MessageResponse("Failed to reschedule flight: " + e.getMessage()));
		}
	}
	
	// Passenger cancels their flight ticket
	@DeleteMapping("/{seatId}/cancel")
	public ResponseEntity<MessageResponse> cancelTicket(@PathVariable String seatId) {
		try {
			// First, get the booking to verify it exists
			Booking booking = bookingService.getBookingBySeatId(seatId);
			if (booking == null) {
				return ResponseEntity.status(404).body(new MessageResponse("Booking not found with seat ID: " + seatId));
			}
			
			// Check if the flight is within cancellation window (e.g., 24 hours before departure)
			// This is a basic check - you can enhance it based on your business rules
			
			// Cancel the booking
			String result = bookingService.cancelBooking(seatId);
			
			return ResponseEntity.ok(new MessageResponse("Ticket cancelled successfully for seat " + seatId + ": " + result));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(new MessageResponse("Invalid request: " + e.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.status(500).body(new MessageResponse("Failed to cancel ticket: " + e.getMessage()));
		}
	}
	
	// Passenger cancels their flight ticket with reason
	@PutMapping("/{seatId}/cancel")
	public ResponseEntity<MessageResponse> cancelTicketWithReason(@PathVariable String seatId, 
															   @RequestBody CancelTicketRequest request) {
		try {
			// First, get the booking to verify it exists
			Booking booking = bookingService.getBookingBySeatId(seatId);
			if (booking == null) {
				return ResponseEntity.status(404).body(new MessageResponse("Booking not found with seat ID: " + seatId));
			}
			
			// Cancel the booking with reason
			String result = bookingService.cancelBookingWithReason(seatId, request.getReason());
			
			return ResponseEntity.ok(new MessageResponse("Ticket cancelled successfully for seat " + seatId + ": " + result));
		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(new MessageResponse("Invalid request: " + e.getMessage()));
		} catch (Exception e) {
			return ResponseEntity.status(500).body(new MessageResponse("Failed to cancel ticket: " + e.getMessage()));
		}
	}
}
