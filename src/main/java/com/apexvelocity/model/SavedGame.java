package com.apexvelocity.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "saved_games", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "slot_name"}))
public class SavedGame {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "slot_name", nullable = false, length = 50)
    private String slotName = "cloud-main";

    @Column(name = "save_version", nullable = false)
    private int saveVersion = 1;

    @Lob
    @Column(name = "save_data", nullable = false, columnDefinition = "LONGTEXT")
    private String saveData;

    private String checksum;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt = Instant.now();

    @PreUpdate
    public void preUpdate() { this.updatedAt = Instant.now(); }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getSlotName() { return slotName; }
    public void setSlotName(String slotName) { this.slotName = slotName; }
    public int getSaveVersion() { return saveVersion; }
    public void setSaveVersion(int saveVersion) { this.saveVersion = saveVersion; }
    public String getSaveData() { return saveData; }
    public void setSaveData(String saveData) { this.saveData = saveData; }
    public String getChecksum() { return checksum; }
    public void setChecksum(String checksum) { this.checksum = checksum; }
    public Instant getUpdatedAt() { return updatedAt; }
}
