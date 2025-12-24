package com.SarathTech.AirlineReservatoinSystems.service;

import java.sql.Time;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.SarathTech.AirlineReservatoinSystems.dto.request.AdminLoginRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.AdminSignupRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.AdminCreateFlightRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.CreateAirportRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.UpdateFlightRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.response.AdminJwtResponse;
import com.SarathTech.AirlineReservatoinSystems.dto.response.MessageResponse;
import com.SarathTech.AirlineReservatoinSystems.model.Admin;
import com.SarathTech.AirlineReservatoinSystems.model.Airport;
import com.SarathTech.AirlineReservatoinSystems.model.Booking;
import com.SarathTech.AirlineReservatoinSystems.model.Flight;
import com.SarathTech.AirlineReservatoinSystems.model.FlightSchedule;
import com.SarathTech.AirlineReservatoinSystems.model.Passenger;
import com.SarathTech.AirlineReservatoinSystems.model.RegisteredUser;
import com.SarathTech.AirlineReservatoinSystems.repository.AdminRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.AirportRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.BookingRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.FlightRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.FlightScheduleRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.PassengerRepository;
import com.SarathTech.AirlineReservatoinSystems.repository.RegisteredUserRepository;
import com.SarathTech.AirlineReservatoinSystems.security.jwt.JwtUtils;

@Service
public class AdminService {
    
    @Autowired
    private AdminRepository adminRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtils jwtUtils;
    
    @Autowired
    private AirportRepository airportRepository;
    
    @Autowired
    private FlightRepository flightRepository;
    
    @Autowired
    private FlightScheduleRepository flightScheduleRepository;
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private PassengerRepository passengerRepository;
    
    @Autowired
    private RegisteredUserRepository registeredUserRepository;
    
    // Admin Authentication
    public Object authenticateAdmin(AdminLoginRequest loginRequest) {
        Optional<Admin> adminOptional = adminRepository.findByUsername(loginRequest.getUsername());
        
        if (adminOptional.isPresent()) {
            Admin admin = adminOptional.get();
            if (passwordEncoder.matches(loginRequest.getPassword(), admin.getPassword())) {
                // Create a simple JWT token for admin
                String jwt = jwtUtils.generateJwtToken(admin.getUsername());
                List<String> roles = List.of(admin.getRole());
                return new AdminJwtResponse(jwt, admin.getAdminId(), admin.getUsername(), 
                                         admin.getEmail(), admin.getFullName(), roles);
            }
        }
        
        return new MessageResponse("Error: Invalid username or password!");
    }
    
    public MessageResponse registerAdmin(AdminSignupRequest signUpRequest) {
        if (adminRepository.existsByUsername(signUpRequest.getUsername())) {
            return new MessageResponse("Error: Username is already taken!");
        }
        
        if (adminRepository.existsByEmail(signUpRequest.getEmail())) {
            return new MessageResponse("Error: Email is already in use!");
        }
        
        Admin admin = new Admin(
            signUpRequest.getUsername(),
            passwordEncoder.encode(signUpRequest.getPassword()),
            signUpRequest.getEmail(),
            signUpRequest.getFullName()
        );
        
        adminRepository.save(admin);
        return new MessageResponse("Admin registered successfully!");
    }
    
    // Airport Management
    public MessageResponse createAirport(CreateAirportRequest request) {
        if (airportRepository.existsById(request.getAirportCode())) {
            return new MessageResponse("Error: Airport code already exists!");
        }
        
        Airport airport = new Airport(
            request.getAirportCode(),
            request.getLocationId(),
            request.getDescription(),
            request.getCountry()
        );
        
        airportRepository.save(airport);
        return new MessageResponse("Airport created successfully!");
    }
    
    public List<Airport> getAllAirports() {
        return airportRepository.findAll();
    }
    
    public MessageResponse deleteAirport(String airportCode) {
        Optional<Airport> airportOptional = airportRepository.findById(airportCode);
        if (airportOptional.isPresent()) {
            // Check if airport is used in flights
            List<Flight> flightsUsingAirport = flightRepository.findAll().stream()
                .filter(flight -> flight.getOrigin().getAirportCode().equals(airportCode) || 
                                flight.getDestination().getAirportCode().equals(airportCode))
                .collect(Collectors.toList());
            
            if (!flightsUsingAirport.isEmpty()) {
                return new MessageResponse("Error: Cannot delete airport as it is used in flights!");
            }
            
            airportRepository.deleteById(airportCode);
            return new MessageResponse("Airport deleted successfully!");
        }
        return new MessageResponse("Error: Airport not found!");
    }
    
    // Flight Management
    public MessageResponse createFlight(AdminCreateFlightRequest request) {
        if (flightRepository.existsById(request.getFlightId())) {
            return new MessageResponse("Error: Flight ID already exists!");
        }
        
        Optional<Airport> originAirport = airportRepository.findById(request.getOriginAirportCode());
        Optional<Airport> destinationAirport = airportRepository.findById(request.getDestinationAirportCode());
        
        if (!originAirport.isPresent() || !destinationAirport.isPresent()) {
            return new MessageResponse("Error: Origin or destination airport not found!");
        }
        
        Flight flight = new Flight(
            request.getFlightId(),
            originAirport.get(),
            destinationAirport.get(),
            request.getDuration()
        );
        
        flightRepository.save(flight);
        return new MessageResponse("Flight created successfully!");
    }
    
    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }
    
    public MessageResponse updateFlight(UpdateFlightRequest request) {
        Optional<Flight> flightOptional = flightRepository.findById(request.getFlightId());
        if (!flightOptional.isPresent()) {
            return new MessageResponse("Error: Flight not found!");
        }
        
        Optional<Airport> originAirport = airportRepository.findById(request.getOriginAirportCode());
        Optional<Airport> destinationAirport = airportRepository.findById(request.getDestinationAirportCode());
        
        if (!originAirport.isPresent() || !destinationAirport.isPresent()) {
            return new MessageResponse("Error: Origin or destination airport not found!");
        }
        
        Flight flight = flightOptional.get();
        flight.setOrigin(originAirport.get());
        flight.setDestination(destinationAirport.get());
        flight.setDuration(request.getDuration());
        
        flightRepository.save(flight);
        return new MessageResponse("Flight updated successfully!");
    }
    
    public MessageResponse deleteFlight(String flightId) {
        Optional<Flight> flightOptional = flightRepository.findById(flightId);
        if (flightOptional.isPresent()) {
            // Check if flight has schedules
            List<FlightSchedule> schedules = flightScheduleRepository.findByFlightFlightId(flightId);
            if (!schedules.isEmpty()) {
                return new MessageResponse("Error: Cannot delete flight as it has schedules!");
            }
            
            flightRepository.deleteById(flightId);
            return new MessageResponse("Flight deleted successfully!");
        }
        return new MessageResponse("Error: Flight not found!");
    }
    
    // Flight Schedule Management
    public MessageResponse createFlightSchedule(String scheduleId, String flightId, Time startingTime, Date startingDate, 
                                              Date stoppingDate, Time stoppingTime, String status, Double price) {
        Optional<Flight> flightOptional = flightRepository.findById(flightId);
        if (!flightOptional.isPresent()) {
            return new MessageResponse("Error: Flight not found!");
        }
        
        FlightSchedule schedule = new FlightSchedule(scheduleId, flightOptional.get(), startingTime, startingDate, 
                                                   stoppingDate, stoppingTime, status, price);
        
        flightScheduleRepository.save(schedule);
        return new MessageResponse("Flight schedule created successfully!");
    }
    
    public List<FlightSchedule> getAllFlightSchedules() {
        return flightScheduleRepository.findAll();
    }
    
    public MessageResponse updateFlightSchedule(String scheduleId, Time startingTime, Date startingDate, 
                                              Date stoppingDate, Time stoppingTime, String status, Double price) {
        Optional<FlightSchedule> scheduleOptional = flightScheduleRepository.findById(scheduleId);
        if (!scheduleOptional.isPresent()) {
            return new MessageResponse("Error: Flight schedule not found!");
        }
        
        FlightSchedule schedule = scheduleOptional.get();
        schedule.setStartingTime(startingTime);
        schedule.setStartingDate(startingDate);
        schedule.setStoppingDate(stoppingDate);
        schedule.setStoppingTime(stoppingTime);
        schedule.setStatus(status);
        schedule.setPrice(price);
        
        flightScheduleRepository.save(schedule);
        return new MessageResponse("Flight schedule updated successfully!");
    }
    
    public MessageResponse deleteFlightSchedule(String scheduleId) {
        Optional<FlightSchedule> scheduleOptional = flightScheduleRepository.findById(scheduleId);
        if (scheduleOptional.isPresent()) {
            // Check if schedule has bookings
            List<Booking> bookings = bookingRepository.findByScheduleId(scheduleId);
            if (!bookings.isEmpty()) {
                return new MessageResponse("Error: Cannot delete schedule as it has bookings!");
            }
            
            flightScheduleRepository.deleteById(scheduleId);
            return new MessageResponse("Flight schedule deleted successfully!");
        }
        return new MessageResponse("Error: Flight schedule not found!");
    }
    
    // Booking Management
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }
    
    public MessageResponse deleteBooking(String seatId) {
        Optional<Booking> bookingOptional = bookingRepository.findById(seatId);
        if (bookingOptional.isPresent()) {
            bookingRepository.deleteById(seatId);
            return new MessageResponse("Booking deleted successfully!");
        }
        return new MessageResponse("Error: Booking not found!");
    }
    
    // Passenger Management
    public List<Passenger> getAllPassengers() {
        return passengerRepository.findAll();
    }
    
    public MessageResponse deletePassenger(Integer passengerId) {
        Optional<Passenger> passengerOptional = passengerRepository.findById(passengerId);
        if (passengerOptional.isPresent()) {
            // Check if passenger has bookings
            List<Booking> bookings = bookingRepository.findByPassengerId(passengerId);
            if (!bookings.isEmpty()) {
                return new MessageResponse("Error: Cannot delete passenger as they have bookings!");
            }
            
            // Delete associated registered user if exists
            registeredUserRepository.findById(passengerId).ifPresent(registeredUserRepository::delete);
            
            passengerRepository.deleteById(passengerId);
            return new MessageResponse("Passenger deleted successfully!");
        }
        return new MessageResponse("Error: Passenger not found!");
    }
    
    // User Management
    public List<RegisteredUser> getAllUsers() {
        return registeredUserRepository.findAll();
    }
    
    public MessageResponse deleteUser(Integer passengerId) {
        Optional<RegisteredUser> userOptional = registeredUserRepository.findById(passengerId);
        if (userOptional.isPresent()) {
            // Check if user has bookings
            List<Booking> bookings = bookingRepository.findByPassengerId(passengerId);
            if (!bookings.isEmpty()) {
                return new MessageResponse("Error: Cannot delete user as they have bookings!");
            }
            
            registeredUserRepository.deleteById(passengerId);
            return new MessageResponse("User deleted successfully!");
        }
        return new MessageResponse("Error: User not found!");
    }
    
    // Dashboard Statistics
    public Object getDashboardStats() {
        long totalAirports = airportRepository.count();
        long totalFlights = flightRepository.count();
        long totalSchedules = flightScheduleRepository.count();
        long totalBookings = bookingRepository.count();
        long totalPassengers = passengerRepository.count();
        long totalUsers = registeredUserRepository.count();
        long totalAdmins = adminRepository.count();
        
        return new DashboardStats(totalAirports, totalFlights, totalSchedules, 
                                totalBookings, totalPassengers, totalUsers, totalAdmins);
    }
    
    // Inner class for dashboard statistics
    public static class DashboardStats {
        private long totalAirports;
        private long totalFlights;
        private long totalSchedules;
        private long totalBookings;
        private long totalPassengers;
        private long totalUsers;
        private long totalAdmins;
        
        public DashboardStats(long totalAirports, long totalFlights, long totalSchedules,
                            long totalBookings, long totalPassengers, long totalUsers, long totalAdmins) {
            this.totalAirports = totalAirports;
            this.totalFlights = totalFlights;
            this.totalSchedules = totalSchedules;
            this.totalBookings = totalBookings;
            this.totalPassengers = totalPassengers;
            this.totalUsers = totalUsers;
            this.totalAdmins = totalAdmins;
        }
        
        // Getters
        public long getTotalAirports() { return totalAirports; }
        public long getTotalFlights() { return totalFlights; }
        public long getTotalSchedules() { return totalSchedules; }
        public long getTotalBookings() { return totalBookings; }
        public long getTotalPassengers() { return totalPassengers; }
        public long getTotalUsers() { return totalUsers; }
        public long getTotalAdmins() { return totalAdmins; }
    }
}
