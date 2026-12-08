package com.apexvelocity.controller;

import com.apexvelocity.dto.GarageDtos.RaceResultRequest;
import com.apexvelocity.model.RaceHistory;
import com.apexvelocity.model.User;
import com.apexvelocity.service.RaceService;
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
@RequestMapping("/api/races")
@Tag(name = "Races", description = "Record race results, scores, replays, and query race history")
public class RaceController {
    private final RaceService raceService;
    private final UserService userService;

    public RaceController(RaceService raceService, UserService userService) {
        this.raceService = raceService;
        this.userService = userService;
    }

    @GetMapping("/history")
    @Operation(summary = "Get player's recent 50 race records")
    public ResponseEntity<List<RaceHistory>> history(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(raceService.getHistory(user.getId()));
    }

    @PostMapping("/record")
    @Operation(summary = "Submit completed race telemetry, rewards, leaderboard update, and replay")
    public ResponseEntity<RaceHistory> record(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody RaceResultRequest req) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(raceService.recordRace(user, req));
    }
}
