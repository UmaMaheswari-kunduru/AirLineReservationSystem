package com.SarathTech.AirlineReservatoinSystems.dto.request;

import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Request DTO for rescheduling flights
 */
public class FlightRescheduleRequest {
    private String scheduleId;
    private String newStartingDate; // Changed to String for JSON compatibility
    private String newStoppingDate; // Changed to String for JSON compatibility
    private String newStartingTime; // Changed to String for JSON compatibility
    private String newStoppingTime; // Changed to String for JSON compatibility
    private String reason;
    private String notificationMessage;

    // Default constructor
    public FlightRescheduleRequest() {}

    // Parameterized constructor
    public FlightRescheduleRequest(String scheduleId, String newStartingDate, String newStoppingDate, 
                                 String newStartingTime, String newStoppingTime, String reason, String notificationMessage) {
        this.scheduleId = scheduleId;
        this.newStartingDate = newStartingDate;
        this.newStoppingDate = newStoppingDate;
        this.newStartingTime = newStartingTime;
        this.newStoppingTime = newStoppingTime;
        this.reason = reason;
        this.notificationMessage = notificationMessage;
    }

    // Getters and Setters
    public String getScheduleId() { return scheduleId; }
    public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }

    public String getNewStartingDate() { return newStartingDate; }
    public void setNewStartingDate(String newStartingDate) { this.newStartingDate = newStartingDate; }

    public String getNewStoppingDate() { return newStoppingDate; }
    public void setNewStoppingDate(String newStoppingDate) { this.newStoppingDate = newStoppingDate; }

    public String getNewStartingTime() { return newStartingTime; }
    public void setNewStartingTime(String newStartingTime) { this.newStartingTime = newStartingTime; }

    public String getNewStoppingTime() { return newStoppingTime; }
    public void setNewStoppingTime(String newStoppingTime) { this.newStoppingTime = newStoppingTime; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public String getNotificationMessage() { return notificationMessage; }
    public void setNotificationMessage(String notificationMessage) { this.notificationMessage = notificationMessage; }

    // Helper methods to convert strings to Date and Time objects
    public Date getNewStartingDateAsDate() throws ParseException {
        if (newStartingDate == null || newStartingDate.isEmpty()) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        return sdf.parse(newStartingDate);
    }

    public Date getNewStoppingDateAsDate() throws ParseException {
        if (newStoppingDate == null || newStoppingDate.isEmpty()) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false);
        return sdf.parse(newStoppingDate);
    }

    public Time getNewStartingTimeAsTime() throws ParseException {
        if (newStartingTime == null || newStartingTime.isEmpty()) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        sdf.setLenient(false);
        Date date = sdf.parse(newStartingTime);
        return new Time(date.getTime());
    }

    public Time getNewStoppingTimeAsTime() throws ParseException {
        if (newStoppingTime == null || newStoppingTime.isEmpty()) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm");
        sdf.setLenient(false);
        Date date = sdf.parse(newStoppingTime);
        return new Time(date.getTime());
    }
}




