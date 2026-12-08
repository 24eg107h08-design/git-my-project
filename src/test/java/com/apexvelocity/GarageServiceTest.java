package com.apexvelocity;

import com.apexvelocity.model.*;
import com.apexvelocity.repository.*;
import com.apexvelocity.service.GarageService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class GarageServiceTest {
    @Autowired private GarageService garageService;
    @Autowired private UserRepository userRepository;
    @Autowired private VehicleRepository vehicleRepository;
    @Test
    void buyVehicleDeductsCoinsAndGrantsOwnership() {
        User u = new User();
        u.setUsername("buyer01");
        u.setEmail("buyer01@example.com");
        u.setPasswordHash("hashed");
        u.setCoins(60000L);
        u = userRepository.save(u);

        Vehicle v = new Vehicle();
        v.setCode("super-valkyrie");
        v.setName("Valkyrie V12");
        v.setCategory(Vehicle.Category.SUPER);
        v.setPrice(45000L);
        v.setHorsepower(780);
        v.setTopSpeed(345);
        v.setAcceleration(9.4);
        v.setHandling(9.1);
        v.setBraking(9.2);
        v.setWeightKg(1290);
        v.setNitroCapacity(130);
        vehicleRepository.save(v);

        UserVehicle owned = garageService.buyVehicle(u, "super-valkyrie");
        assertNotNull(owned.getId());
        assertEquals(15000L, u.getCoins());
    }
}
