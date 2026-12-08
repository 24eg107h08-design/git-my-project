package com.apexvelocity.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tracks")
public class Track {
    public enum Difficulty { EASY, MEDIUM, HARD, EXTREME }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 64)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 64)
    private String environment;

    @Column(name = "length_km", nullable = false)
    private double lengthKm;

    @Column(name = "laps_default", nullable = false)
    private int lapsDefault = 3;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty = Difficulty.MEDIUM;

    @Column(name = "unlock_career_stage", nullable = false)
    private int unlockCareerStage = 1;

    @Column(columnDefinition = "TEXT")
    private String description;

    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }
    public double getLengthKm() { return lengthKm; }
    public void setLengthKm(double lengthKm) { this.lengthKm = lengthKm; }
    public int getLapsDefault() { return lapsDefault; }
    public void setLapsDefault(int lapsDefault) { this.lapsDefault = lapsDefault; }
    public Difficulty getDifficulty() { return difficulty; }
    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }
    public int getUnlockCareerStage() { return unlockCareerStage; }
    public void setUnlockCareerStage(int unlockCareerStage) { this.unlockCareerStage = unlockCareerStage; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
