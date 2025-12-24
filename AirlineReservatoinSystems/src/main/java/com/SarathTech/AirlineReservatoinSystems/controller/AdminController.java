package com.SarathTech.AirlineReservatoinSystems.controller;

import java.sql.Time;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SarathTech.AirlineReservatoinSystems.dto.request.AdminLoginRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.AdminSignupRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.AdminCreateFlightRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.CreateAirportRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.UpdateFlightRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.response.AdminJwtResponse;
import com.SarathTech.AirlineReservatoinSystems.dto.response.MessageResponse;
import com.SarathTech.AirlineReservatoinSystems.model.Airport;
import com.SarathTech.AirlineReservatoinSystems.model.Booking;
import com.SarathTech.AirlineReservatoinSystems.model.Flight;
import com.SarathTech.AirlineReservatoinSystems.model.FlightSchedule;
import com.SarathTech.AirlineReservatoinSystems.model.Passenger;
import com.SarathTech.AirlineReservatoinSystems.model.RegisteredUser;
import com.SarathTech.AirlineReservatoinSystems.service.AdminService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/admin")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    // Admin Authentication
    @PostMapping("/signin")
    public ResponseEntity<?> authenticateAdmin(@Valid @RequestBody AdminLoginRequest loginRequest) {
        Object response = adminService.authenticateAdmin(loginRequest);
        if (response instanceof AdminJwtResponse) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
    
    @PostMapping("/signup")
    public ResponseEntity<MessageResponse> registerAdmin(@Valid @RequestBody AdminSignupRequest signUpRequest) {
        MessageResponse response = adminService.registerAdmin(signUpRequest);
        return ResponseEntity.ok(response);
    }
    
    // Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboardStats() {
        Object stats = adminService.getDashboardStats();
        return ResponseEntity.ok(stats);
    }
    
    // Airport Management
    @PostMapping("/airports")
    public ResponseEntity<MessageResponse> createAirport(@Valid @RequestBody CreateAirportRequest request) {
        MessageResponse response = adminService.createAirport(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/airports")
    public ResponseEntity<List<Airport>> getAllAirports() {
        List<Airport> airports = adminService.getAllAirports();
        return ResponseEntity.ok(airports);
    }
    
    @DeleteMapping("/airports/{airportCode}")
    public ResponseEntity<MessageResponse> deleteAirport(@PathVariable String airportCode) {
        MessageResponse response = adminService.deleteAirport(airportCode);
        return ResponseEntity.ok(response);
    }
    
    // Flight Management
    @PostMapping("/flights")
    public ResponseEntity<MessageResponse> createFlight(@Valid @RequestBody AdminCreateFlightRequest request) {
        MessageResponse response = adminService.createFlight(request);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/flights")
    public ResponseEntity<List<Flight>> getAllFlights() {
        List<Flight> flights = adminService.getAllFlights();
        return ResponseEntity.ok(flights);
    }
    
    @PutMapping("/flights")
    public ResponseEntity<MessageResponse> updateFlight(@Valid @RequestBody UpdateFlightRequest request) {
        MessageResponse response = adminService.updateFlight(request);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/flights/{flightId}")
    public ResponseEntity<MessageResponse> deleteFlight(@PathVariable String flightId) {
        MessageResponse response = adminService.deleteFlight(flightId);
        return ResponseEntity.ok(response);
    }
    
    // Flight Schedule Management
    @PostMapping("/schedules")
    public ResponseEntity<MessageResponse> createFlightSchedule(
            @RequestParam String scheduleId,
            @RequestParam String flightId,
            @RequestParam Time startingTime,
            @RequestParam Date startingDate,
            @RequestParam Date stoppingDate,
            @RequestParam Time stoppingTime,
            @RequestParam String status,
            @RequestParam Double price) {
        MessageResponse response = adminService.createFlightSchedule(scheduleId, flightId, startingTime, 
                                                                   startingDate, stoppingDate, stoppingTime, status, price);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/schedules")
    public ResponseEntity<List<FlightSchedule>> getAllFlightSchedules() {
        List<FlightSchedule> schedules = adminService.getAllFlightSchedules();
        return ResponseEntity.ok(schedules);
    }
    
    @PutMapping("/schedules/{scheduleId}")
    public ResponseEntity<MessageResponse> updateFlightSchedule(
            @PathVariable String scheduleId,
            @RequestParam Time startingTime,
            @RequestParam Date startingDate,
            @RequestParam Date stoppingDate,
            @RequestParam Time stoppingTime,
            @RequestParam String status,
            @RequestParam Double price) {
        MessageResponse response = adminService.updateFlightSchedule(scheduleId, startingTime, startingDate, 
                                                                   stoppingDate, stoppingTime, status, price);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/schedules/{scheduleId}")
    public ResponseEntity<MessageResponse> deleteFlightSchedule(@PathVariable String scheduleId) {
        MessageResponse response = adminService.deleteFlightSchedule(scheduleId);
        return ResponseEntity.ok(response);
    }
    
    // Booking Management
    @GetMapping("/bookings")
    public ResponseEntity<List<Booking>> getAllBookings() {
        List<Booking> bookings = adminService.getAllBookings();
        return ResponseEntity.ok(bookings);
    }
    
    @DeleteMapping("/bookings/{seatId}")
    public ResponseEntity<MessageResponse> deleteBooking(@PathVariable String seatId) {
        MessageResponse response = adminService.deleteBooking(seatId);
        return ResponseEntity.ok(response);
    }
    
    // Passenger Management
    @GetMapping("/passengers")
    public ResponseEntity<List<Passenger>> getAllPassengers() {
        List<Passenger> passengers = adminService.getAllPassengers();
        return ResponseEntity.ok(passengers);
    }
    
    @DeleteMapping("/passengers/{passengerId}")
    public ResponseEntity<MessageResponse> deletePassenger(@PathVariable Integer passengerId) {
        MessageResponse response = adminService.deletePassenger(passengerId);
        return ResponseEntity.ok(response);
    }
    
    // User Management
    @GetMapping("/users")
    public ResponseEntity<List<RegisteredUser>> getAllUsers() {
        List<RegisteredUser> users = adminService.getAllUsers();
        return ResponseEntity.ok(users);
    }
    
    @DeleteMapping("/users/{passengerId}")
    public ResponseEntity<MessageResponse> deleteUser(@PathVariable Integer passengerId) {
        MessageResponse response = adminService.deleteUser(passengerId);
        return ResponseEntity.ok(response);
    }
}
