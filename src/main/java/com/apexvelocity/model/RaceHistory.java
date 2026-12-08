package com.apexvelocity.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "race_history")
public class RaceHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "track_id")
    private Track track;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @Column(name = "game_mode", nullable = false, length = 40)
    private String gameMode;

    @Column(nullable = false, length = 32)
    private String weather = "SUNNY";

    @Column(nullable = false)
    private int position;

    @Column(name = "total_racers", nullable = false)
    private int totalRacers;

    @Column(name = "total_time_ms", nullable = false)
    private long totalTimeMs;

    @Column(name = "best_lap_ms")
    private Long bestLapMs;

    @Column(name = "drift_score", nullable = false)
    private int driftScore = 0;

    @Column(name = "speed_bonus", nullable = false)
    private int speedBonus = 0;

    @Column(name = "clean_driving_bonus", nullable = false)
    private int cleanDrivingBonus = 0;

    @Column(name = "nitro_bonus", nullable = false)
    private int nitroBonus = 0;

    @Column(name = "coins_earned", nullable = false)
    private long coinsEarned = 0L;

    @Column(name = "xp_earned", nullable = false)
    private long xpEarned = 0L;

    @Lob
    @Column(name = "replay_data", columnDefinition = "LONGTEXT")
    private String replayData;

    @Column(name = "raced_at", nullable = false, updatable = false)
    private Instant racedAt = Instant.now();

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Track getTrack() { return track; }
    public void setTrack(Track track) { this.track = track; }
    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
    public String getGameMode() { return gameMode; }
    public void setGameMode(String gameMode) { this.gameMode = gameMode; }
    public String getWeather() { return weather; }
    public void setWeather(String weather) { this.weather = weather; }
    public int getPosition() { return position; }
    public void setPosition(int position) { this.position = position; }
    public int getTotalRacers() { return totalRacers; }
    public void setTotalRacers(int totalRacers) { this.totalRacers = totalRacers; }
    public long getTotalTimeMs() { return totalTimeMs; }
    public void setTotalTimeMs(long totalTimeMs) { this.totalTimeMs = totalTimeMs; }
    public Long getBestLapMs() { return bestLapMs; }
    public void setBestLapMs(Long bestLapMs) { this.bestLapMs = bestLapMs; }
    public int getDriftScore() { return driftScore; }
    public void setDriftScore(int driftScore) { this.driftScore = driftScore; }
    public int getSpeedBonus() { return speedBonus; }
    public void setSpeedBonus(int speedBonus) { this.speedBonus = speedBonus; }
    public int getCleanDrivingBonus() { return cleanDrivingBonus; }
    public void setCleanDrivingBonus(int cleanDrivingBonus) { this.cleanDrivingBonus = cleanDrivingBonus; }
    public int getNitroBonus() { return nitroBonus; }
    public void setNitroBonus(int nitroBonus) { this.nitroBonus = nitroBonus; }
    public long getCoinsEarned() { return coinsEarned; }
    public void setCoinsEarned(long coinsEarned) { this.coinsEarned = coinsEarned; }
    public long getXpEarned() { return xpEarned; }
    public void setXpEarned(long xpEarned) { this.xpEarned = xpEarned; }
    public String getReplayData() { return replayData; }
    public void setReplayData(String replayData) { this.replayData = replayData; }
    public Instant getRacedAt() { return racedAt; }
}
