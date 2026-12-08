package com.apexvelocity.controller;

import com.apexvelocity.model.Vehicle;
import com.apexvelocity.repository.VehicleRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@Tag(name = "Vehicles", description = "Public vehicle catalog across all 7 categories")
public class VehicleController {
    private final VehicleRepository vehicleRepository;

    public VehicleController(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @GetMapping
    @Operation(summary = "List all vehicles or filter by category")
    public ResponseEntity<List<Vehicle>> list(@RequestParam(required = false) Vehicle.Category category) {
        List<Vehicle> result = category == null
                ? vehicleRepository.findAll()
                : vehicleRepository.findByCategory(category);
        return ResponseEntity.ok(result);
    }
}
