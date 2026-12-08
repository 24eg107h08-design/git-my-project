package com.apexvelocity.controller;

import com.apexvelocity.model.Purchase;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.PurchaseRepository;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchases")
@Tag(name = "Purchases & Inventory", description = "Purchase history and unlocked inventory audit")
public class PurchaseController {
    private final PurchaseRepository purchaseRepository;
    private final UserService userService;

    public PurchaseController(PurchaseRepository purchaseRepository, UserService userService) {
        this.purchaseRepository = purchaseRepository;
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "List player's purchase transactions")
    public ResponseEntity<List<Purchase>> list(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(purchaseRepository.findByUserIdOrderByPurchasedAtDesc(user.getId()));
    }
}
