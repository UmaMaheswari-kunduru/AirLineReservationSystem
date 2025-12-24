package com.SarathTech.AirlineReservatoinSystems.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.SarathTech.AirlineReservatoinSystems.model.Passenger;

@Repository
public interface PassengerRepository extends JpaRepository<Passenger, Integer> {
    // You can add custom query methods here if needed
}
