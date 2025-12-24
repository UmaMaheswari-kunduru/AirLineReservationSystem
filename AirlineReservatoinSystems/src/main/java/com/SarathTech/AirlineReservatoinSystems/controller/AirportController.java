package com.SarathTech.AirlineReservatoinSystems.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SarathTech.AirlineReservatoinSystems.dto.response.MessageResponse;
import com.SarathTech.AirlineReservatoinSystems.model.Airport;
import com.SarathTech.AirlineReservatoinSystems.repository.AirportRepository;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/airports")
public class AirportController {

    @Autowired
    private AirportRepository airportRepository;

    @PostMapping("/create")
    public ResponseEntity<MessageResponse> createAirport(@RequestBody Airport airport) {
        try {
            Airport savedAirport = airportRepository.save(airport);
            return ResponseEntity.ok(new MessageResponse("Airport created successfully: " + savedAirport.getAirportCode()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new MessageResponse("Failed to create airport: " + e.getMessage()));
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<Airport>> getAllAirports() {
        try {
            List<Airport> airports = airportRepository.findAll();
            return ResponseEntity.ok(airports);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}





