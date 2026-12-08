package com.apexvelocity.controller;

import com.apexvelocity.model.LeaderboardEntry;
import com.apexvelocity.model.User;
import com.apexvelocity.service.LeaderboardService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaderboards")
@Tag(name = "Leaderboards", description = "Global, Weekly, Monthly, and Friends rankings")
public class LeaderboardController {
    private final LeaderboardService leaderboardService;
    private final UserService userService;

    public LeaderboardController(LeaderboardService leaderboardService, UserService userService) {
        this.leaderboardService = leaderboardService;
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Get overall rankings by period (GLOBAL, WEEKLY, MONTHLY)")
    public ResponseEntity<List<LeaderboardEntry>> overall(
            @RequestParam(defaultValue = "GLOBAL") LeaderboardEntry.PeriodType period) {
        return ResponseEntity.ok(leaderboardService.getOverallRankings(period));
    }

    @GetMapping("/track/{trackCode}")
    @Operation(summary = "Get fastest lap rankings for a specific track")
    public ResponseEntity<List<LeaderboardEntry>> byTrack(
            @PathVariable String trackCode,
            @RequestParam(defaultValue = "GLOBAL") LeaderboardEntry.PeriodType period) {
        return ResponseEntity.ok(leaderboardService.getByTrackAndPeriod(trackCode, period));
    }

    @GetMapping("/friends")
    @Operation(summary = "Get rankings filtered to accepted friends")
    public ResponseEntity<List<LeaderboardEntry>> friends(@AuthenticationPrincipal UserDetails principal) {
        if (principal == null) return ResponseEntity.ok(List.of());
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(leaderboardService.getFriendsRankings(user));
    }
}
