package com.apexvelocity.controller;

import com.apexvelocity.dto.AuthDtos.UserProfileDto;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.UserRepository;
import com.apexvelocity.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
@Tag(name = "Admin", description = "Role-protected administrative management endpoints")
public class AdminController {
    private final UserRepository userRepository;
    private final AuthService authService;

    public AdminController(UserRepository userRepository, AuthService authService) {
        this.userRepository = userRepository;
        this.authService = authService;
    }

    @GetMapping("/users")
    @Operation(summary = "List all registered players (ADMIN only)")
    public ResponseEntity<List<UserProfileDto>> listUsers() {
        return ResponseEntity.ok(userRepository.findAll().stream().map(authService::toProfileDto).toList());
    }

    @PatchMapping("/users/{id}/coins")
    @Operation(summary = "Adjust player coin balance (ADMIN only)")
    public ResponseEntity<UserProfileDto> grantCoins(@PathVariable long id, @RequestBody Map<String, Long> body) {
        User user = userRepository.findById(id).orElseThrow();
        user.setCoins(body.getOrDefault("coins", user.getCoins()));
        return ResponseEntity.ok(authService.toProfileDto(userRepository.save(user)));
    }
}
