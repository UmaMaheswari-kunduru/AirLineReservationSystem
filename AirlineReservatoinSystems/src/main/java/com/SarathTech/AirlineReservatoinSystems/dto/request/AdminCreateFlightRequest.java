package com.SarathTech.AirlineReservatoinSystems.dto.request;

import java.sql.Time;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AdminCreateFlightRequest {
    
    @NotBlank
    private String flightId;
    
    @NotBlank
    private String originAirportCode;
    
    @NotBlank
    private String destinationAirportCode;
    
    @NotNull
    private Time duration;
    
    public AdminCreateFlightRequest() {}
    
    public AdminCreateFlightRequest(String flightId, String originAirportCode, String destinationAirportCode, Time duration) {
        this.flightId = flightId;
        this.originAirportCode = originAirportCode;
        this.destinationAirportCode = destinationAirportCode;
        this.duration = duration;
    }
    
    public String getFlightId() {
        return flightId;
    }
    
    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }
    
    public String getOriginAirportCode() {
        return originAirportCode;
    }
    
    public void setOriginAirportCode(String originAirportCode) {
        this.originAirportCode = originAirportCode;
    }
    
    public String getDestinationAirportCode() {
        return destinationAirportCode;
    }
    
    public void setDestinationAirportCode(String destinationAirportCode) {
        this.destinationAirportCode = destinationAirportCode;
    }
    
    public Time getDuration() {
        return duration;
    }
    
    public void setDuration(Time duration) {
        this.duration = duration;
    }
}
