package com.apexvelocity.controller;

import com.apexvelocity.model.Achievement;
import com.apexvelocity.model.User;
import com.apexvelocity.model.UserAchievement;
import com.apexvelocity.service.AchievementService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/achievements")
@Tag(name = "Achievements", description = "Achievement catalog and player progress")
public class AchievementController {
    private final AchievementService achievementService;
    private final UserService userService;

    public AchievementController(AchievementService achievementService, UserService userService) {
        this.achievementService = achievementService;
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "List all achievements")
    public ResponseEntity<List<Achievement>> all() {
        return ResponseEntity.ok(achievementService.listAll());
    }

    @GetMapping("/me")
    @Operation(summary = "List player's achievement progress and unlocks")
    public ResponseEntity<List<UserAchievement>> mine(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(achievementService.getUserAchievements(user.getId()));
    }
}
