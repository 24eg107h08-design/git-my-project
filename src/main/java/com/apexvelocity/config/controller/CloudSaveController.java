package com.apexvelocity.controller;

import com.apexvelocity.dto.GarageDtos.CloudSaveRequest;
import com.apexvelocity.model.SavedGame;
import com.apexvelocity.model.User;
import com.apexvelocity.service.CloudSaveService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cloud-saves")
@Tag(name = "Cloud Saves", description = "Save and restore game progress across devices")
public class CloudSaveController {
    private final CloudSaveService cloudSaveService;
    private final UserService userService;

    public CloudSaveController(CloudSaveService cloudSaveService, UserService userService) {
        this.cloudSaveService = cloudSaveService;
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "List cloud save slots")
    public ResponseEntity<List<SavedGame>> list(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(cloudSaveService.listSaves(user.getId()));
    }

    @PutMapping
    @Operation(summary = "Upload or overwrite a cloud save slot")
    public ResponseEntity<SavedGame> upsert(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody CloudSaveRequest req) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(cloudSaveService.upsertSave(user, req));
    }
}
