package com.apexvelocity.dto;

import jakarta.validation.constraints.*;

public class AuthDtos {
    public record RegisterRequest(
            @NotBlank @Size(min = 3, max = 30) String username,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 6, max = 100) String password,
            String avatarId
    ) {}

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password
    ) {}

    public record PasswordResetRequest(
            @NotBlank @Email String email
    ) {}

    public record PasswordResetConfirmRequest(
            @NotBlank String token,
            @NotBlank @Size(min = 6, max = 100) String newPassword
    ) {}

    public record AuthResponse(
            String accessToken,
            String refreshToken,
            UserProfileDto user
    ) {}

    public record UserProfileDto(
            Long id,
            String username,
            String email,
            String avatarId,
            boolean guest,
            boolean twoFactorEnabled,
            long coins,
            long xp,
            int level,
            int totalRaces,
            int totalWins,
            long totalDriftScore,
            double totalDistanceKm,
            int careerStage
    ) {}
}
