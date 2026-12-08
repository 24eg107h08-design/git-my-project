package com.apexvelocity.controller;

import com.apexvelocity.dto.AuthDtos.UserProfileDto;
import com.apexvelocity.model.User;
import com.apexvelocity.service.AuthService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@Tag(name = "Users", description = "Player profile, avatar, and statistics")
public class UserController {
    private final UserService userService;
    private final AuthService authService;

    public UserController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @GetMapping("/me")
    @Operation(summary = "Get current authenticated player's profile and statistics")
    public ResponseEntity<UserProfileDto> me(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(authService.toProfileDto(user));
    }

    @PutMapping("/me")
    @Operation(summary = "Update avatar or 2FA settings")
    public ResponseEntity<UserProfileDto> updateMe(
            @AuthenticationPrincipal UserDetails principal,
            @RequestBody Map<String, Object> body) {
        User user = userService.getByUsername(principal.getUsername());
        String avatarId = body.get("avatarId") instanceof String s ? s : null;
        Boolean twoFactor = body.get("twoFactorEnabled") instanceof Boolean b ? b : null;
        return ResponseEntity.ok(authService.toProfileDto(userService.updateProfile(user, avatarId, twoFactor)));
    }
}
