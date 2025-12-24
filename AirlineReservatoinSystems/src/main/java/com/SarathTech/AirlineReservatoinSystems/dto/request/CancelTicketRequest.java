package com.SarathTech.AirlineReservatoinSystems.dto.request;

/**
 * Request DTO for canceling flight tickets
 */
public class CancelTicketRequest {
    private String reason;
    private String cancellationType; // "FULL", "PARTIAL", "REFUND_REQUEST"
    private String contactNumber;
    private String email;

    // Default constructor
    public CancelTicketRequest() {}

    // Parameterized constructor
    public CancelTicketRequest(String reason, String cancellationType, String contactNumber, String email) {
        this.reason = reason;
        this.cancellationType = cancellationType;
        this.contactNumber = contactNumber;
        this.email = email;
    }

    // Getters and Setters
    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getCancellationType() {
        return cancellationType;
    }

    public void setCancellationType(String cancellationType) {
        this.cancellationType = cancellationType;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
