package com.SarathTech.AirlineReservatoinSystems.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SarathTech.AirlineReservatoinSystems.model.RegisteredUser;

import java.util.Optional;

@Repository
public interface RegisteredUserRepository extends JpaRepository<RegisteredUser, Integer> {
    boolean existsByUsername(String username);
    Optional<RegisteredUser> findByUsername(String username);
}

