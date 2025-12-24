package com.SarathTech.AirlineReservatoinSystems.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

/**
 * Service for fetching real-time flight data from external APIs
 */
@Service
public class FlightDataService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    
    // API key for flight data service (e.g., AviationStack, FlightAware, etc.)
    @Value("${flight.api.key:demo}")
    private String apiKey;
    
    // Base URL for flight data API
    @Value("${flight.api.url:https://api.aviationstack.com/v1}")
    private String apiUrl;
    
    public FlightDataService() {
        this.restTemplate = new RestTemplate();
        this.objectMapper = new ObjectMapper();
    }
    
    /**
     * Get real-time flight status by flight number
     * 
     * @param flightNumber The flight number (e.g., "BA123")
     * @return Map containing flight status information
     */
    public Map<String, Object> getFlightStatus(String flightNumber) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            
            String url = apiUrl + "/flights?access_key=" + apiKey + "&flight_iata=" + flightNumber;
            
            ResponseEntity<String> response = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                new HttpEntity<>(headers),
                String.class
            );
            
            JsonNode root = objectMapper.readTree(response.getBody());
            
            // Process the response and extract relevant information
            Map<String, Object> flightInfo = new HashMap<>();
            if (root.has("data") && root.get("data").isArray() && root.get("data").size() > 0) {
                JsonNode flight = root.get("data").get(0);
                
                // Extract flight status
                if (flight.has("flight_status")) {
                    flightInfo.put("status", flight.get("flight_status").asText());
                }
                
                // Extract departure information
                if (flight.has("departure")) {
                    JsonNode departure = flight.get("departure");
                    if (departure.has("scheduled")) {
                        flightInfo.put("scheduledDeparture", departure.get("scheduled").asText());
                    }
                    if (departure.has("actual")) {
                        flightInfo.put("actualDeparture", departure.get("actual").asText());
                    }
                    if (departure.has("delay")) {
                        flightInfo.put("departureDelay", departure.get("delay").asInt());
                    }
                }
                
                // Extract arrival information
                if (flight.has("arrival")) {
                    JsonNode arrival = flight.get("arrival");
                    if (arrival.has("scheduled")) {
                        flightInfo.put("scheduledArrival", arrival.get("scheduled").asText());
                    }
                    if (arrival.has("actual")) {
                        flightInfo.put("actualArrival", arrival.get("actual").asText());
                    }
                    if (arrival.has("delay")) {
                        flightInfo.put("arrivalDelay", arrival.get("delay").asInt());
                    }
                }
            }
            
            return flightInfo;
        } catch (Exception e) {
            // In case of any error, return a map with error information
            Map<String, Object> errorInfo = new HashMap<>();
            errorInfo.put("error", "Failed to fetch flight status: " + e.getMessage());
            return errorInfo;
        }
    }
    
    /**
     * Get available flights between two airports on a specific date
     * 
     * @param departureAirport IATA code of departure airport (e.g., "LHR")
     * @param arrivalAirport IATA code of arrival airport (e.g., "JFK")
     * @param date Date in format YYYY-MM-DD
     * @return Map containing available flights information
     */
    public Map<String, Object> getAvailableFlights(String departureAirport, String arrivalAirport, String date) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            
            String url = apiUrl + "/flights?access_key=" + apiKey + 
                    "&dep_iata=" + departureAirport + 
                    "&arr_iata=" + arrivalAirport + 
                    "&flight_date=" + date;
            
            ResponseEntity<String> response = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                new HttpEntity<>(headers),
                String.class
            );
            
            JsonNode root = objectMapper.readTree(response.getBody());
            
            // Process the response and extract relevant information
            Map<String, Object> flightsInfo = new HashMap<>();
            if (root.has("data") && root.get("data").isArray()) {
                flightsInfo.put("totalFlights", root.get("data").size());
                flightsInfo.put("flights", root.get("data"));
            }
            
            return flightsInfo;
        } catch (Exception e) {
            // In case of any error, return a map with error information
            Map<String, Object> errorInfo = new HashMap<>();
            errorInfo.put("error", "Failed to fetch available flights: " + e.getMessage());
            return errorInfo;
        }
    }
    
    /**
     * Get airport information by IATA code
     * 
     * @param iataCode IATA code of the airport (e.g., "LHR")
     * @return Map containing airport information
     */
    public Map<String, Object> getAirportInfo(String iataCode) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.set("Accept", "application/json");
            
            String url = apiUrl + "/airports?access_key=" + apiKey + "&iata_code=" + iataCode;
            
            ResponseEntity<String> response = restTemplate.exchange(
                url, 
                HttpMethod.GET, 
                new HttpEntity<>(headers),
                String.class
            );
            
            JsonNode root = objectMapper.readTree(response.getBody());
            
            // Process the response and extract relevant information
            Map<String, Object> airportInfo = new HashMap<>();
            if (root.has("data") && root.get("data").isArray() && root.get("data").size() > 0) {
                JsonNode airport = root.get("data").get(0);
                
                if (airport.has("airport_name")) {
                    airportInfo.put("name", airport.get("airport_name").asText());
                }
                if (airport.has("city")) {
                    airportInfo.put("city", airport.get("city").asText());
                }
                if (airport.has("country")) {
                    airportInfo.put("country", airport.get("country").asText());
                }
                if (airport.has("timezone")) {
                    airportInfo.put("timezone", airport.get("timezone").asText());
                }
            }
            
            return airportInfo;
        } catch (Exception e) {
            // In case of any error, return a map with error information
            Map<String, Object> errorInfo = new HashMap<>();
            errorInfo.put("error", "Failed to fetch airport information: " + e.getMessage());
            return errorInfo;
        }
    }
}