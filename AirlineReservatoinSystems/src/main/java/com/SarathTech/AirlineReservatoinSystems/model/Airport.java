package com.SarathTech.AirlineReservatoinSystems.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "airport")
public class Airport {
    
    @Id
    @Column(name = "airport_code")
    private String airportCode;
    
    @Column(name = "location_ID")
    private String locationId;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "country")
    private String country;
    
    // Default constructor
    public Airport() {
    }
    
    // Parameterized constructor
    public Airport(String airportCode, String locationId, String description, String country) {
        this.airportCode = airportCode;
        this.locationId = locationId;
        this.description = description;
        this.country = country;
    }
    
    // Getters and Setters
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