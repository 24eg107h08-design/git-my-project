package com.apexvelocity.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {
    public enum Category { SPORTS, SUPER, SUV, TRUCK, ELECTRIC, MUSCLE, FORMULA }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 64)
    private String code;

    @Column(nullable = false, length = 100)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Category category;

    @Column(nullable = false)
    private long price;

    @Column(nullable = false)
    private int horsepower;

    @Column(name = "top_speed", nullable = false)
    private int topSpeed;

    @Column(nullable = false)
    private double acceleration;

    @Column(nullable = false)
    private double handling;

    @Column(nullable = false)
    private double braking;

    @Column(name = "weight_kg", nullable = false)
    private int weightKg;

    @Column(name = "nitro_capacity", nullable = false)
    private int nitroCapacity;

    @Column(name = "unlock_career_stage", nullable = false)
    private int unlockCareerStage = 1;

    @Column(name = "primary_color", nullable = false, length = 16)
    private String primaryColor = "#ef4444";

    @Column(columnDefinition = "TEXT")
    private String description;

    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }
    public int getHorsepower() { return horsepower; }
    public void setHorsepower(int horsepower) { this.horsepower = horsepower; }
    public int getTopSpeed() { return topSpeed; }
    public void setTopSpeed(int topSpeed) { this.topSpeed = topSpeed; }
    public double getAcceleration() { return acceleration; }
    public void setAcceleration(double acceleration) { this.acceleration = acceleration; }
    public double getHandling() { return handling; }
    public void setHandling(double handling) { this.handling = handling; }
    public double getBraking() { return braking; }
    public void setBraking(double braking) { this.braking = braking; }
    public int getWeightKg() { return weightKg; }
    public void setWeightKg(int weightKg) { this.weightKg = weightKg; }
    public int getNitroCapacity() { return nitroCapacity; }
    public void setNitroCapacity(int nitroCapacity) { this.nitroCapacity = nitroCapacity; }
    public int getUnlockCareerStage() { return unlockCareerStage; }
    public void setUnlockCareerStage(int unlockCareerStage) { this.unlockCareerStage = unlockCareerStage; }
    public String getPrimaryColor() { return primaryColor; }
    public void setPrimaryColor(String primaryColor) { this.primaryColor = primaryColor; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
