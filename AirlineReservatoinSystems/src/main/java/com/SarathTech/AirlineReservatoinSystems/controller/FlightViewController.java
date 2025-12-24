package com.SarathTech.AirlineReservatoinSystems.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller for flight-related view pages
 */
@Controller
public class FlightViewController {

    /**
     * Display the flight search page
     * @return the flight search template name
     */
    @GetMapping("/flights")
    public String flightSearchPage() {
        return "flight-search";
    }
    
    /**
     * Display the flight details page
     * @param scheduleId the flight schedule ID
     * @return the flight details template name
     */
    @GetMapping("/flights/details/{scheduleId}")
    public String flightDetailsPage() {
        return "flight-details";
    }
}