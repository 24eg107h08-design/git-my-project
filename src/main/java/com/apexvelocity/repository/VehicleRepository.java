package com.apexvelocity.repository;

import com.apexvelocity.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    Optional<Vehicle> findByCode(String code);
    List<Vehicle> findByCategory(Vehicle.Category category);
}
