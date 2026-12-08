package com.apexvelocity.controller;

import com.apexvelocity.dto.GarageDtos.SettingsUpdateRequest;
import com.apexvelocity.model.User;
import com.apexvelocity.service.SettingsService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/settings")
@Tag(name = "Settings", description = "Persist and sync all 12 client settings modules")
public class SettingsController {
    private final SettingsService settingsService;
    private final UserService userService;

    public SettingsController(SettingsService settingsService, UserService userService) {
        this.settingsService = settingsService;
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Get saved JSON settings")
    public ResponseEntity<Map<String, String>> get(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(Map.of("settingsJson", settingsService.getSettings(user)));
    }

    @PutMapping
    @Operation(summary = "Update saved JSON settings")
    public ResponseEntity<Map<String, Object>> save(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody SettingsUpdateRequest req) {
        User user = userService.getByUsername(principal.getUsername());
        var saved = settingsService.saveSettings(user, req.settingsJson());
        return ResponseEntity.ok(Map.of("updatedAt", saved.getUpdatedAt()));
    }
}
