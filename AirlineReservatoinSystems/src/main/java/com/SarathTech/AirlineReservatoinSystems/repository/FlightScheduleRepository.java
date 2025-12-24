package com.SarathTech.AirlineReservatoinSystems.repository;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.SarathTech.AirlineReservatoinSystems.model.FlightSchedule;

@Repository
public interface FlightScheduleRepository extends JpaRepository<FlightSchedule, String> {
    
    @Query("SELECT fs FROM FlightSchedule fs JOIN fs.flight f " +
           "WHERE f.origin.airportCode = :fromAirport " +
           "AND f.destination.airportCode = :toAirport " +
           "AND fs.startingDate = :bookingDate " +
           "ORDER BY fs.startingTime")
    List<FlightSchedule> findFlights(
            @Param("fromAirport") String fromAirport,
            @Param("toAirport") String toAirport,
            @Param("bookingDate") Date bookingDate);
    
    @Query("SELECT fs FROM FlightSchedule fs WHERE fs.startingDate = :bookingDate ORDER BY fs.startingTime")
    List<FlightSchedule> findFlightsByDate(@Param("bookingDate") Date bookingDate);
    
    List<FlightSchedule> findByFlightFlightId(String flightId);
}
