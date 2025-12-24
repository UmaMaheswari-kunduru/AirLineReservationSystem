package com.SarathTech.AirlineReservatoinSystems.model;

import java.sql.Time;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "flight")
public class Flight {
    
    @Id
    @Column(name = "flight_ID", length = 15)
    private String flightId;
    
    @ManyToOne
    @JoinColumn(name = "origin", referencedColumnName = "airport_code")
    private Airport origin;
    
    @ManyToOne
    @JoinColumn(name = "destination", referencedColumnName = "airport_code")
    private Airport destination;
    
    @Column(name = "duration")
    private Time duration;

	public String getFlightId() {
		return flightId;
	}

	public void setFlightId(String flightId) {
		this.flightId = flightId;
	}

	public Airport getOrigin() {
		return origin;
	}

	public void setOrigin(Airport origin) {
		this.origin = origin;
	}

	public Airport getDestination() {
		return destination;
	}

	public void setDestination(Airport destination) {
		this.destination = destination;
	}

	public Time getDuration() {
		return duration;
	}

	public void setDuration(Time duration) {
		this.duration = duration;
	}

	public Flight() {
		super();
	}

	public Flight(String flightId, Airport origin, Airport destination, Time duration) {
		super();
		this.flightId = flightId;
		this.origin = origin;
		this.destination = destination;
		this.duration = duration;
	}
    

}