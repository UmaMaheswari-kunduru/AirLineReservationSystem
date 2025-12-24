package com.SarathTech.AirlineReservatoinSystems.dto.request;

import java.sql.Time;
import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateFlightRequest {
    
    @NotBlank
    private String flightId;
    
    @NotBlank
    private String originAirportCode;
    
    @NotBlank
    private String destinationAirportCode;
    
    @NotNull
    private Time duration;
    
    @NotBlank
    private String scheduleId;
    
    @NotNull
    private Time startingTime;
    
    @NotNull
    private Date startingDate;
    
    @NotNull
    private Date stoppingDate;
    
    @NotNull
    private Time stoppingTime;
    
    public CreateFlightRequest() {}
    
    public CreateFlightRequest(String flightId, String originAirportCode, String destinationAirportCode, 
                             Time duration, String scheduleId, Time startingTime, Date startingDate, 
                             Date stoppingDate, Time stoppingTime) {
        this.flightId = flightId;
        this.originAirportCode = originAirportCode;
        this.destinationAirportCode = destinationAirportCode;
        this.duration = duration;
        this.scheduleId = scheduleId;
        this.startingTime = startingTime;
        this.startingDate = startingDate;
        this.stoppingDate = stoppingDate;
        this.stoppingTime = stoppingTime;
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
    
    public String getScheduleId() {
        return scheduleId;
    }
    
    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }
    
    public Time getStartingTime() {
        return startingTime;
    }
    
    public void setStartingTime(Time startingTime) {
        this.startingTime = startingTime;
    }
    
    public Date getStartingDate() {
        return startingDate;
    }
    
    public void setStartingDate(Date startingDate) {
        this.startingDate = startingDate;
    }
    
    public Date getStoppingDate() {
        return stoppingDate;
    }
    
    public void setStoppingDate(Date stoppingDate) {
        this.stoppingDate = stoppingDate;
    }
    
    public Time getStoppingTime() {
        return stoppingTime;
    }
    
    public void setStoppingTime(Time stoppingTime) {
        this.stoppingTime = stoppingTime;
    }
}





