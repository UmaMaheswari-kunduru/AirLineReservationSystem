package com.SarathTech.AirlineReservatoinSystems.dto.request;

/**
 * Request DTO for searching flights by date only.
 */
public class DateOnlyFlightSearchRequest {
    private String bookingDate;
    
    public String getBookingDate() {
        return bookingDate;
    }
    
    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }
}






