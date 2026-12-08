package com.apexvelocity.controller;

import com.apexvelocity.model.DailyReward;
import com.apexvelocity.model.User;
import com.apexvelocity.service.DailyRewardService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/daily-rewards")
@Tag(name = "Daily Rewards", description = "Streak-based daily rewards and mystery boxes")
public class DailyRewardController {
    private final DailyRewardService dailyRewardService;
    private final UserService userService;

    public DailyRewardController(DailyRewardService dailyRewardService, UserService userService) {
        this.dailyRewardService = dailyRewardService;
        this.userService = userService;
    }

    @GetMapping("/history")
    @Operation(summary = "Get daily reward claim history")
    public ResponseEntity<List<DailyReward>> history(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(dailyRewardService.getClaimHistory(user.getId()));
    }

    @PostMapping("/claim")
    @Operation(summary = "Claim today's daily reward")
    public ResponseEntity<DailyReward> claim(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(dailyRewardService.claimDaily(user));
    }
}
