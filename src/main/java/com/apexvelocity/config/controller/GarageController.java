package com.apexvelocity.controller;

import com.apexvelocity.dto.GarageDtos.*;
import com.apexvelocity.model.User;
import com.apexvelocity.model.UserVehicle;
import com.apexvelocity.service.GarageService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/garage")
@Tag(name = "Garage", description = "Buy, sell, select, upgrade, and customize player vehicles")
public class GarageController {
    private final GarageService garageService;
    private final UserService userService;

    public GarageController(GarageService garageService, UserService userService) {
        this.garageService = garageService;
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Get player's owned vehicles, upgrades, and customizations")
    public ResponseEntity<List<UserVehicle>> getGarage(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(garageService.getUserGarage(user));
    }

    @PostMapping("/buy")
    @Operation(summary = "Purchase a vehicle")
    public ResponseEntity<UserVehicle> buy(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody PurchaseVehicleRequest req) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(garageService.buyVehicle(user, req.vehicleCode()));
    }

    @PostMapping("/sell/{vehicleCode}")
    @Operation(summary = "Sell an owned vehicle for 60% coin refund")
    public ResponseEntity<Map<String, Object>> sell(
            @AuthenticationPrincipal UserDetails principal,
            @PathVariable String vehicleCode) {
        User user = userService.getByUsername(principal.getUsername());
        long refund = garageService.sellVehicle(user, vehicleCode);
        return ResponseEntity.ok(Map.of("refundCoins", refund, "coins", user.getCoins()));
    }

    @PostMapping("/select/{vehicleCode}")
    @Operation(summary = "Select active vehicle for racing")
    public ResponseEntity<UserVehicle> select(
            @AuthenticationPrincipal UserDetails principal,
            @PathVariable String vehicleCode) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(garageService.selectVehicle(user, vehicleCode));
    }

    @PostMapping("/upgrade")
    @Operation(summary = "Upgrade engine, suspension, brake, turbo, or nitro")
    public ResponseEntity<UserVehicle> upgrade(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody UpgradeRequest req) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(garageService.upgradePart(user, req));
    }

    @PutMapping("/customize")
    @Operation(summary = "Customize paint, vinyl wrap, wheels, rims, tires, spoilers, body kits, neon, tint, plate")
    public ResponseEntity<UserVehicle> customize(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody CustomizationRequest req) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(garageService.customizeVehicle(user, req));
    }
}
