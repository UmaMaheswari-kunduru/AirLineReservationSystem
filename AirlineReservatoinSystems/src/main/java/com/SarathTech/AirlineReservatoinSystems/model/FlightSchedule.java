package com.SarathTech.AirlineReservatoinSystems.model;

import java.sql.Time;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "flight_schedule")
public class FlightSchedule {
    @Id
    @Column(name = "schedule_ID", length = 15)
    private String scheduleId;

    @ManyToOne
    @JoinColumn(name = "flight_ID")
    private Flight flight;

    // Commented out Aircraft reference if missing
    // @ManyToOne
    // @JoinColumn(name = "airplane_ID")
    // private Aircraft aircraft;

    @Column(name = "starting_time")
    private Time startingTime;

    @Temporal(TemporalType.DATE)
    @Column(name = "starting_date")
    private Date startingDate;

    @Temporal(TemporalType.DATE)
    @Column(name = "stopping_date")
    private Date stoppingDate;

    @Column(name = "stopping_time")
    private Time stoppingTime;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "price")
    private Double price;

    public FlightSchedule() {}

    public FlightSchedule(String scheduleId, Flight flight, Time startingTime, Date startingDate, Date stoppingDate, Time stoppingTime) {
        this.scheduleId = scheduleId;
        this.flight = flight;
        this.startingTime = startingTime;
        this.startingDate = startingDate;
        this.stoppingDate = stoppingDate;
        this.stoppingTime = stoppingTime;
    }
    
    public FlightSchedule(String scheduleId, Flight flight, Time startingTime, Date startingDate, Date stoppingDate, Time stoppingTime, String status, Double price) {
        this.scheduleId = scheduleId;
        this.flight = flight;
        this.startingTime = startingTime;
        this.startingDate = startingDate;
        this.stoppingDate = stoppingDate;
        this.stoppingTime = stoppingTime;
        this.status = status;
        this.price = price;
    }

    public String getScheduleId() { return scheduleId; }
    public void setScheduleId(String scheduleId) { this.scheduleId = scheduleId; }
    public Flight getFlight() { return flight; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public Time getStartingTime() { return startingTime; }
    public void setStartingTime(Time startingTime) { this.startingTime = startingTime; }
    public Date getStartingDate() { return startingDate; }
    public void setStartingDate(Date startingDate) { this.startingDate = startingDate; }
    public Date getStoppingDate() { return stoppingDate; }
    public void setStoppingDate(Date stoppingDate) { this.stoppingDate = stoppingDate; }
    public Time getStoppingTime() { return stoppingTime; }
    public void setStoppingTime(Time stoppingTime) { this.stoppingTime = stoppingTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
}