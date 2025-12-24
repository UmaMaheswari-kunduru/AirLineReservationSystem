package com.SarathTech.AirlineReservatoinSystems.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SarathTech.AirlineReservatoinSystems.model.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, String> {
    
    List<Booking> findByPassengerId(Integer passengerId);
    
    List<Booking> findByScheduleId(String scheduleId);
}



