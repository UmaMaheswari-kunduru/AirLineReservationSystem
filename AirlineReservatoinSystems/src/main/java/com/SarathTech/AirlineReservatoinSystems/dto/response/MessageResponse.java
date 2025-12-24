package com.SarathTech.AirlineReservatoinSystems.dto.response;

public class MessageResponse {
    private String message;
    private boolean success;

    public MessageResponse() {
    }

    public MessageResponse(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public MessageResponse(String message) {
        this.message = message;
        this.success = false;
    }

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

    // Getters and setters
    // ...
    
    
}