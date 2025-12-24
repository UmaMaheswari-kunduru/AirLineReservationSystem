package com.SarathTech.AirlineReservatoinSystems.dto.request;

public class CreateBookingRequest {
	private String seatId;
	private String date; // yyyy-MM-dd
	private Integer passengerId;
	private String scheduleId;
	private String paymentId;

	public String getSeatId() { return seatId; }
	public void setSeatId(String seatId) { this.seatId = seatId; }
	public String getDate() { return date; }
	public void setDate(String date) { this.date = date; }
	public Integer getPassengerId() { return passengerId; }
	public void setPassengerId(Integer passengerId) { this.passengerId = passengerId; }
	public String getScheduleId() { return scheduleId; }
	public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }
	public String getPaymentId() { return paymentId; }
	public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
}





