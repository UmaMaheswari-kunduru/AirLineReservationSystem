package com.SarathTech.AirlineReservatoinSystems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SarathTech.AirlineReservatoinSystems.dto.request.DateOnlyFlightSearchRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.request.FlightSearchRequest;
import com.SarathTech.AirlineReservatoinSystems.dto.response.DetailedFlightResponse;
import com.SarathTech.AirlineReservatoinSystems.dto.response.FlightResponse;
import com.SarathTech.AirlineReservatoinSystems.service.FlightService;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @PostMapping("/search")
    public ResponseEntity<List<FlightResponse>> searchFlights(@RequestBody FlightSearchRequest request) {
        if (request.getFromAirport() == null || request.getToAirport() == null || request.getBookingDate() == null) {
            return ResponseEntity.badRequest().build();
        }
        
        List<FlightResponse> flights = flightService.searchFlights(
                request.getFromAirport(),
                request.getToAirport(),
                request.getBookingDate());
        
        return ResponseEntity.ok(flights);
    }
    
    @GetMapping("/search/date/{bookingDate}")
    public ResponseEntity<List<FlightResponse>> searchFlightsByDate(@PathVariable String bookingDate) {
        if (bookingDate == null || bookingDate.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        try {
            List<FlightResponse> flights = flightService.searchFlightsByDate(bookingDate);
            return ResponseEntity.ok(flights);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/search/date")
    public ResponseEntity<List<FlightResponse>> searchFlightsByDatePost(@RequestBody DateOnlyFlightSearchRequest request) {
        if (request.getBookingDate() == null || request.getBookingDate().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        try {
            List<FlightResponse> flights = flightService.searchFlightsByDate(request.getBookingDate());
            return ResponseEntity.ok(flights);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/details/{scheduleId}")
    public ResponseEntity<DetailedFlightResponse> getFlightDetails(@PathVariable String scheduleId) {
        if (scheduleId == null || scheduleId.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        
        DetailedFlightResponse flightDetails = flightService.getDetailedFlightInfo(scheduleId);
        
        if (flightDetails == null) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(flightDetails);
    }
}