package com.apexvelocity.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "vehicle_upgrades")
public class VehicleUpgrade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @OneToOne(optional = false)
    @JoinColumn(name = "user_vehicle_id", unique = true)
    private UserVehicle userVehicle;

    @Column(name = "engine_level", nullable = false)
    private int engineLevel = 1;

    @Column(name = "suspension_level", nullable = false)
    private int suspensionLevel = 1;

    @Column(name = "brake_level", nullable = false)
    private int brakeLevel = 1;

    @Column(name = "turbo_level", nullable = false)
    private int turboLevel = 1;

    @Column(name = "nitro_level", nullable = false)
    private int nitroLevel = 1;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() { this.updatedAt = Instant.now(); }

    public Long getId() { return id; }
    public UserVehicle getUserVehicle() { return userVehicle; }
    public void setUserVehicle(UserVehicle userVehicle) { this.userVehicle = userVehicle; }
    public int getEngineLevel() { return engineLevel; }
    public void setEngineLevel(int engineLevel) { this.engineLevel = engineLevel; }
    public int getSuspensionLevel() { return suspensionLevel; }
    public void setSuspensionLevel(int suspensionLevel) { this.suspensionLevel = suspensionLevel; }
    public int getBrakeLevel() { return brakeLevel; }
    public void setBrakeLevel(int brakeLevel) { this.brakeLevel = brakeLevel; }
    public int getTurboLevel() { return turboLevel; }
    public void setTurboLevel(int turboLevel) { this.turboLevel = turboLevel; }
    public int getNitroLevel() { return nitroLevel; }
    public void setNitroLevel(int nitroLevel) { this.nitroLevel = nitroLevel; }
}
