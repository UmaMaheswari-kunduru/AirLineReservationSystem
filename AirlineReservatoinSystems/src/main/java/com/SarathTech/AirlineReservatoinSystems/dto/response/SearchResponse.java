package com.SarathTech.AirlineReservatoinSystems.dto.response;

import java.util.List;

/**
 * Enhanced response DTO for flight searches with alternative suggestions
 */
public class SearchResponse {
    private List<FlightResponse> flights;
    private boolean hasResults;
    private String message;
    private List<String> alternativeRoutes;
    private List<String> nearbyAirports;
    private List<String> alternativeDates;
    private String searchQuery;
    private String suggestion;

    // Default constructor
    public SearchResponse() {}

    // Constructor for successful search
    public SearchResponse(List<FlightResponse> flights, String searchQuery) {
        this.flights = flights;
        this.hasResults = flights != null && !flights.isEmpty();
        this.searchQuery = searchQuery;
        
        if (this.hasResults) {
            this.message = "Found " + flights.size() + " flight(s) for your search.";
        } else {
            this.message = "No flights found for the specified route and date.";
        }
    }

    // Constructor for no results with suggestions
    public SearchResponse(String searchQuery, List<String> alternativeRoutes, 
                         List<String> nearbyAirports, List<String> alternativeDates) {
        this.flights = null;
        this.hasResults = false;
        this.searchQuery = searchQuery;
        this.alternativeRoutes = alternativeRoutes;
        this.nearbyAirports = nearbyAirports;
        this.alternativeDates = alternativeDates;
        
        StringBuilder messageBuilder = new StringBuilder();
        messageBuilder.append("No flights found for ").append(searchQuery).append(". ");
        
        if (alternativeRoutes != null && !alternativeRoutes.isEmpty()) {
            messageBuilder.append("Try these alternative routes: ").append(String.join(", ", alternativeRoutes)).append(". ");
        }
        
        if (nearbyAirports != null && !nearbyAirports.isEmpty()) {
            messageBuilder.append("Consider nearby airports: ").append(String.join(", ", nearbyAirports)).append(". ");
        }
        
        if (alternativeDates != null && !alternativeDates.isEmpty()) {
            messageBuilder.append("Try these dates: ").append(String.join(", ", alternativeDates)).append(". ");
        }
        
        this.message = messageBuilder.toString();
        
        // Generate suggestion
        this.suggestion = generateSuggestion(alternativeRoutes, nearbyAirports, alternativeDates);
    }

    // Getters and Setters
    public List<FlightResponse> getFlights() {
        return flights;
    }

    public void setFlights(List<FlightResponse> flights) {
        this.flights = flights;
    }

    public boolean isHasResults() {
        return hasResults;
    }

    public void setHasResults(boolean hasResults) {
        this.hasResults = hasResults;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<String> getAlternativeRoutes() {
        return alternativeRoutes;
    }

    public void setAlternativeRoutes(List<String> alternativeRoutes) {
        this.alternativeRoutes = alternativeRoutes;
    }

    public List<String> getNearbyAirports() {
        return nearbyAirports;
    }

    public void setNearbyAirports(List<String> nearbyAirports) {
        this.nearbyAirports = nearbyAirports;
    }

    public List<String> getAlternativeDates() {
        return alternativeDates;
    }

    public void setAlternativeDates(List<String> alternativeDates) {
        this.alternativeDates = alternativeDates;
    }

    public String getSearchQuery() {
        return searchQuery;
    }

    public void setSearchQuery(String searchQuery) {
        this.searchQuery = searchQuery;
    }

    public String getSuggestion() {
        return suggestion;
    }

    public void setSuggestion(String suggestion) {
        this.suggestion = suggestion;
    }

    // Helper method to generate suggestions
    private String generateSuggestion(List<String> alternativeRoutes, 
                                    List<String> nearbyAirports, 
                                    List<String> alternativeDates) {
        StringBuilder suggestion = new StringBuilder();
        
        if (alternativeRoutes != null && !alternativeRoutes.isEmpty()) {
            suggestion.append("Try searching for: ").append(alternativeRoutes.get(0));
        } else if (nearbyAirports != null && !nearbyAirports.isEmpty()) {
            suggestion.append("Try searching from nearby airport: ").append(nearbyAirports.get(0));
        } else if (alternativeDates != null && !alternativeDates.isEmpty()) {
            suggestion.append("Try searching for date: ").append(alternativeDates.get(0));
        } else {
            suggestion.append("Try adjusting your search criteria or contact customer support.");
        }
        
        return suggestion.toString();
    }
}



