package com.apexvelocity.service;

import com.apexvelocity.dto.GarageDtos.RaceResultRequest;
import com.apexvelocity.exception.ResourceNotFoundException;
import com.apexvelocity.model.*;
import com.apexvelocity.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class RaceService {
    private final RaceHistoryRepository raceHistoryRepository;
    private final TrackRepository trackRepository;
    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final LeaderboardRepository leaderboardRepository;
    private final AchievementService achievementService;

    public RaceService(
            RaceHistoryRepository raceHistoryRepository,
            TrackRepository trackRepository,
            VehicleRepository vehicleRepository,
            UserRepository userRepository,
            LeaderboardRepository leaderboardRepository,
            AchievementService achievementService) {
        this.raceHistoryRepository = raceHistoryRepository;
        this.trackRepository = trackRepository;
        this.vehicleRepository = vehicleRepository;
        this.userRepository = userRepository;
        this.leaderboardRepository = leaderboardRepository;
        this.achievementService = achievementService;
    }

    public List<RaceHistory> getHistory(Long userId) {
        return raceHistoryRepository.findTop50ByUserIdOrderByRacedAtDesc(userId);
    }

    @Transactional
    public RaceHistory recordRace(User user, RaceResultRequest req) {
        Track track = trackRepository.findByCode(req.trackCode())
                .orElseThrow(() -> new ResourceNotFoundException("Track not found: " + req.trackCode()));
        Vehicle vehicle = vehicleRepository.findByCode(req.vehicleCode())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found: " + req.vehicleCode()));

        long positionCoins = Math.max(200L, (long) (req.totalRacers() - req.position() + 1) * 450L);
        long bonusCoins = Math.round((req.driftScore() * 0.1) + req.speedBonus() + req.cleanDrivingBonus() + req.nitroBonus());
        long totalCoins = positionCoins + bonusCoins;
        long totalXp = Math.max(100L, (long) (req.totalRacers() - req.position() + 1) * 150L + (req.driftScore() / 50));

        RaceHistory rh = new RaceHistory();
        rh.setUser(user);
        rh.setTrack(track);
        rh.setVehicle(vehicle);
        rh.setGameMode(req.gameMode());
        rh.setWeather(req.weather() != null ? req.weather() : "SUNNY");
        rh.setPosition(req.position());
        rh.setTotalRacers(req.totalRacers());
        rh.setTotalTimeMs(req.totalTimeMs());
        rh.setBestLapMs(req.bestLapMs());
        rh.setDriftScore(req.driftScore());
        rh.setSpeedBonus(req.speedBonus());
        rh.setCleanDrivingBonus(req.cleanDrivingBonus());
        rh.setNitroBonus(req.nitroBonus());
        rh.setCoinsEarned(totalCoins);
        rh.setXpEarned(totalXp);
        rh.setReplayData(req.replayData());
        RaceHistory saved = raceHistoryRepository.save(rh);

        // Update user progression
        user.setCoins(user.getCoins() + totalCoins);
        user.setXp(user.getXp() + totalXp);
        user.setTotalRaces(user.getTotalRaces() + 1);
        if (req.position() == 1) {
            user.setTotalWins(user.getTotalWins() + 1);
            if ("CAREER".equalsIgnoreCase(req.gameMode())) {
                user.setCareerStage(Math.min(10, user.getCareerStage() + 1));
            }
        }
        user.setTotalDriftScore(user.getTotalDriftScore() + req.driftScore());
        user.setTotalDistanceKm(user.getTotalDistanceKm() + Math.max(0.0, req.distanceKm()));
        userRepository.save(user);

        // Update leaderboards across GLOBAL, WEEKLY, MONTHLY
        long totalScore = totalCoins + req.driftScore();
        for (LeaderboardEntry.PeriodType pt : LeaderboardEntry.PeriodType.values()) {
            LeaderboardEntry entry = new LeaderboardEntry();
            entry.setUser(user);
            entry.setTrack(track);
            entry.setVehicle(vehicle);
            entry.setPeriodType(pt);
            entry.setBestTimeMs(req.bestLapMs() != null ? req.bestLapMs() : req.totalTimeMs());
            entry.setScore(totalScore);
            entry.setRecordedAt(Instant.now());
            leaderboardRepository.save(entry);
        }

        // Evaluate achievements
        if (user.getTotalWins() >= 1) {
            achievementService.updateProgress(user, "first-win", user.getTotalWins());
        }
        achievementService.updateProgress(user, "100-races", user.getTotalRaces());
        achievementService.updateProgress(user, "drift-master", (int) Math.min(Integer.MAX_VALUE, user.getTotalDriftScore()));
        if (req.topSpeedReachedKmh() >= 350) {
            achievementService.updateProgress(user, "speed-demon", (int) Math.round(req.topSpeedReachedKmh()));
        }

        return saved;
    }
}
