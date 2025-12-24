package com.SarathTech.AirlineReservatoinSystems.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateAirportRequest {
    
    @NotBlank
    @Size(min = 3, max = 10)
    private String airportCode;
    
    @NotBlank
    @Size(max = 50)
    private String locationId;
    
    @NotBlank
    @Size(max = 200)
    private String description;
    
    @NotBlank
    @Size(max = 100)
    private String country;
    
    public CreateAirportRequest() {}
    
    public CreateAirportRequest(String airportCode, String locationId, String description, String country) {
        this.airportCode = airportCode;
        this.locationId = locationId;
        this.description = description;
        this.country = country;
    }
    
    public String getAirportCode() {
        return airportCode;
    }
    
    public void setAirportCode(String airportCode) {
        this.airportCode = airportCode;
    }
    
    public String getLocationId() {
        return locationId;
    }
    
    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
}
