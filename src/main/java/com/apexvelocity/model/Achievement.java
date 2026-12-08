package com.apexvelocity.model;

import jakarta.persistence.*;

@Entity
@Table(name = "achievements")
public class Achievement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 64)
    private String code;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(name = "target_value", nullable = false)
    private int targetValue = 1;

    @Column(name = "reward_coins", nullable = false)
    private long rewardCoins = 500L;

    @Column(name = "reward_xp", nullable = false)
    private long rewardXp = 250L;

    @Column(name = "badge_icon", nullable = false, length = 64)
    private String badgeIcon = "trophy";

    public Long getId() { return id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public int getTargetValue() { return targetValue; }
    public void setTargetValue(int targetValue) { this.targetValue = targetValue; }
    public long getRewardCoins() { return rewardCoins; }
    public void setRewardCoins(long rewardCoins) { this.rewardCoins = rewardCoins; }
    public long getRewardXp() { return rewardXp; }
    public void setRewardXp(long rewardXp) { this.rewardXp = rewardXp; }
    public String getBadgeIcon() { return badgeIcon; }
    public void setBadgeIcon(String badgeIcon) { this.badgeIcon = badgeIcon; }
}
