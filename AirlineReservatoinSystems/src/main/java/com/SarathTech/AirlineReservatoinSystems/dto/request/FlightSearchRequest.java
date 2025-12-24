package com.SarathTech.AirlineReservatoinSystems.dto.request;

public class FlightSearchRequest {
    private String fromAirport;
    private String toAirport;
    private String bookingDate;

    public String getFromAirport() { return fromAirport; }
    public void setFromAirport(String fromAirport) { this.fromAirport = fromAirport; }
    public String getToAirport() { return toAirport; }
    public void setToAirport(String toAirport) { this.toAirport = toAirport; }
    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }
}