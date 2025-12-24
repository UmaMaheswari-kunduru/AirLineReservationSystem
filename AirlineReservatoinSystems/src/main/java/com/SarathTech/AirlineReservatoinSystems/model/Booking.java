package com.SarathTech.AirlineReservatoinSystems.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import java.util.Date;

@Entity
@Table(name = "booking")
public class Booking {
    @Id
    @Column(name = "seat_ID")
    private String seatId;

    @Column(name = "date")
    @Temporal(TemporalType.DATE)
    private Date date;

    @Column(name = "passenger_ID")
    private Integer passengerId;

    @Column(name = "schedule_ID")
    private String scheduleId;

    @Column(name = "payment_ID")
    private String paymentId;

    @ManyToOne
    @JoinColumn(name = "passenger_ID", insertable = false, updatable = false)
    private Passenger passenger;

    @ManyToOne
    @JoinColumn(name = "schedule_ID", insertable = false, updatable = false)
    private FlightSchedule flightSchedule;

    // Default constructor
    public Booking() {}

    // Parameterized constructor
    public Booking(String seatId, Date date, Integer passengerId, String scheduleId, String paymentId) {
        this.seatId = seatId;
        this.date = date;
        this.passengerId = passengerId;
        this.scheduleId = scheduleId;
        this.paymentId = paymentId;
    }

    // Getters and Setters
    public String getSeatId() { return seatId; }
    public void setSeatId(String seatId) { this.seatId = seatId; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public Integer getPassengerId() { return passengerId; }
    public void setPassengerId(Integer passengerId) { this.passengerId = passengerId; }
    public String getScheduleId() { return scheduleId; }
    public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public Passenger getPassenger() { return passenger; }
    public void setPassenger(Passenger passenger) { this.passenger = passenger; }
    public FlightSchedule getFlightSchedule() { return flightSchedule; }
    public void setFlightSchedule(FlightSchedule flightSchedule) { this.flightSchedule = flightSchedule; }
}