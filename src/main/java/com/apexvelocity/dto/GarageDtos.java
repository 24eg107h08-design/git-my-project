package com.apexvelocity.dto;

import jakarta.validation.constraints.*;

public class GarageDtos {
    public record PurchaseVehicleRequest(@NotBlank String vehicleCode) {}

    public record UpgradeRequest(
            @NotBlank String vehicleCode,
            @NotBlank @Pattern(regexp = "engine|suspension|brake|turbo|nitro") String part
    ) {}

    public record CustomizationRequest(
            @NotBlank String vehicleCode,
            String paintColor,
            String paintFinish,
            String vinylWrap,
            String wheelStyle,
            String rimColor,
            String tireType,
            String spoilerStyle,
            String bodyKit,
            String neonColor,
            Boolean neonEnabled,
            @Min(0) @Max(1) Double windowTint,
            @Size(max = 16) String licensePlate
    ) {}

    public record RaceResultRequest(
            @NotBlank String trackCode,
            @NotBlank String vehicleCode,
            @NotBlank String gameMode,
            String weather,
            @Min(1) int position,
            @Min(1) int totalRacers,
            @Min(100) long totalTimeMs,
            Long bestLapMs,
            int driftScore,
            int speedBonus,
            int cleanDrivingBonus,
            int nitroBonus,
            double distanceKm,
            double topSpeedReachedKmh,
            String replayData
    ) {}

    public record CloudSaveRequest(
            @NotBlank String slotName,
            @NotBlank String saveData,
            String checksum
    ) {}

    public record SettingsUpdateRequest(
            @NotBlank String settingsJson
    ) {}

    public record FriendRequest(@NotBlank String friendUsername) {}
}
