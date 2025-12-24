package com.SarathTech.AirlineReservatoinSystems.dto.response;

public class FlightResponse {
    private String flightId;
    private String scheduleId;
    private String startingTime;
    private String stoppingTime;
    private String startingDate;
    private String stoppingDate;
    private String origin;
    private String originCity;
    private String originCountry;
    private String destination;
    private String destinationCity;
    private String destinationCountry;
    private String aircraftModel;
    private String duration;
    private String flightStatus;
    private Double price;
    private Integer availableSeats;

    public String getFlightId() { return flightId; }
    public void setFlightId(String flightId) { this.flightId = flightId; }
    public String getScheduleId() { return scheduleId; }
    public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }
    public String getStartingTime() { return startingTime; }
    public void setStartingTime(String startingTime) { this.startingTime = startingTime; }
    public String getStoppingTime() { return stoppingTime; }
    public void setStoppingTime(String stoppingTime) { this.stoppingTime = stoppingTime; }
    public String getStartingDate() { return startingDate; }
    public void setStartingDate(String startingDate) { this.startingDate = startingDate; }
    public String getStoppingDate() { return stoppingDate; }
    public void setStoppingDate(String stoppingDate) { this.stoppingDate = stoppingDate; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getOriginCity() { return originCity; }
    public void setOriginCity(String originCity) { this.originCity = originCity; }
    public String getOriginCountry() { return originCountry; }
    public void setOriginCountry(String originCountry) { this.originCountry = originCountry; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public String getDestinationCity() { return destinationCity; }
    public void setDestinationCity(String destinationCity) { this.destinationCity = destinationCity; }
    public String getDestinationCountry() { return destinationCountry; }
    public void setDestinationCountry(String destinationCountry) { this.destinationCountry = destinationCountry; }
    public String getAircraftModel() { return aircraftModel; }
    public void setAircraftModel(String aircraftModel) { this.aircraftModel = aircraftModel; }
    public String getDuration() { return duration; }
    public void setDuration(String duration) { this.duration = duration; }
    public String getFlightStatus() { return flightStatus; }
    public void setFlightStatus(String flightStatus) { this.flightStatus = flightStatus; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getAvailableSeats() { return availableSeats; }
    public void setAvailableSeats(Integer availableSeats) { this.availableSeats = availableSeats; }
}