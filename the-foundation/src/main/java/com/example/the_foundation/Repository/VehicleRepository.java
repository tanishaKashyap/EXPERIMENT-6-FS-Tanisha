package com.example.the_foundation.Repository;

import com.example.the_foundation.Entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Custom query method (important for assignment)
    Optional<Vehicle> findByRegistrationNo(String registrationNo);
}