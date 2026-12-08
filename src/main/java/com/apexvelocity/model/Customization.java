package com.apexvelocity.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "customizations")
public class Customization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @OneToOne(optional = false)
    @JoinColumn(name = "user_vehicle_id", unique = true)
    private UserVehicle userVehicle;

    @Column(name = "paint_color", nullable = false, length = 16)
    private String paintColor = "#ef4444";

    @Column(name = "paint_finish", nullable = false, length = 32)
    private String paintFinish = "metallic";

    @Column(name = "vinyl_wrap", nullable = false, length = 64)
    private String vinylWrap = "none";

    @Column(name = "wheel_style", nullable = false, length = 64)
    private String wheelStyle = "sport-5";

    @Column(name = "rim_color", nullable = false, length = 16)
    private String rimColor = "#e2e8f0";

    @Column(name = "tire_type", nullable = false, length = 32)
    private String tireType = "street";

    @Column(name = "spoiler_style", nullable = false, length = 64)
    private String spoilerStyle = "none";

    @Column(name = "body_kit", nullable = false, length = 64)
    private String bodyKit = "stock";

    @Column(name = "neon_color", nullable = false, length = 16)
    private String neonColor = "#06b6d4";

    @Column(name = "neon_enabled", nullable = false)
    private boolean neonEnabled = false;

    @Column(name = "window_tint", nullable = false)
    private double windowTint = 0.35;

    @Column(name = "license_plate", nullable = false, length = 16)
    private String licensePlate = "APEX-01";

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() { this.updatedAt = Instant.now(); }

    public Long getId() { return id; }
    public UserVehicle getUserVehicle() { return userVehicle; }
    public void setUserVehicle(UserVehicle userVehicle) { this.userVehicle = userVehicle; }
    public String getPaintColor() { return paintColor; }
    public void setPaintColor(String paintColor) { this.paintColor = paintColor; }
    public String getPaintFinish() { return paintFinish; }
    public void setPaintFinish(String paintFinish) { this.paintFinish = paintFinish; }
    public String getVinylWrap() { return vinylWrap; }
    public void setVinylWrap(String vinylWrap) { this.vinylWrap = vinylWrap; }
    public String getWheelStyle() { return wheelStyle; }
    public void setWheelStyle(String wheelStyle) { this.wheelStyle = wheelStyle; }
    public String getRimColor() { return rimColor; }
    public void setRimColor(String rimColor) { this.rimColor = rimColor; }
    public String getTireType() { return tireType; }
    public void setTireType(String tireType) { this.tireType = tireType; }
    public String getSpoilerStyle() { return spoilerStyle; }
    public void setSpoilerStyle(String spoilerStyle) { this.spoilerStyle = spoilerStyle; }
    public String getBodyKit() { return bodyKit; }
    public void setBodyKit(String bodyKit) { this.bodyKit = bodyKit; }
    public String getNeonColor() { return neonColor; }
    public void setNeonColor(String neonColor) { this.neonColor = neonColor; }
    public boolean isNeonEnabled() { return neonEnabled; }
    public void setNeonEnabled(boolean neonEnabled) { this.neonEnabled = neonEnabled; }
    public double getWindowTint() { return windowTint; }
    public void setWindowTint(double windowTint) { this.windowTint = windowTint; }
    public String getLicensePlate() { return licensePlate; }
    public void setLicensePlate(String licensePlate) { this.licensePlate = licensePlate; }
}
