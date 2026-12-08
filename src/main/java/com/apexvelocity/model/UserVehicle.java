package com.apexvelocity.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "user_vehicles", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "vehicle_id"}))
public class UserVehicle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "vehicle_id")
    private Vehicle vehicle;

    @Column(name = "is_selected", nullable = false)
    private boolean selected = false;

    @Column(name = "purchased_at", nullable = false, updatable = false)
    private Instant purchasedAt = Instant.now();

    @OneToOne(mappedBy = "userVehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    private VehicleUpgrade upgrades;

    @OneToOne(mappedBy = "userVehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    private Customization customization;

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Vehicle getVehicle() { return vehicle; }
    public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }
    public boolean isSelected() { return selected; }
    public void setSelected(boolean selected) { this.selected = selected; }
    public Instant getPurchasedAt() { return purchasedAt; }
    public VehicleUpgrade getUpgrades() { return upgrades; }
    public void setUpgrades(VehicleUpgrade upgrades) { this.upgrades = upgrades; }
    public Customization getCustomization() { return customization; }
    public void setCustomization(Customization customization) { this.customization = customization; }
}
