package com.SarathTech.AirlineReservatoinSystems.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SarathTech.AirlineReservatoinSystems.model.Airport;

@Repository
public interface AirportRepository extends JpaRepository<Airport, String> {
    // Custom query methods can be added here
}





