package com.apexvelocity.repository;

import com.apexvelocity.model.UserVehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserVehicleRepository extends JpaRepository<UserVehicle, Long> {
    List<UserVehicle> findByUserId(Long userId);
    Optional<UserVehicle> findByUserIdAndVehicleId(Long userId, Long vehicleId);
    Optional<UserVehicle> findByUserIdAndVehicleCode(Long userId, String code);
    long countByUserId(Long userId);
}
