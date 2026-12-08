package com.apexvelocity.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "daily_rewards")
public class DailyReward {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "day_number", nullable = false)
    private int dayNumber;

    @Column(name = "streak_count", nullable = false)
    private int streakCount = 1;

    @ManyToOne
    @JoinColumn(name = "reward_id")
    private Reward reward;

    @Column(name = "coins_awarded", nullable = false)
    private long coinsAwarded = 0L;

    @Column(name = "xp_awarded", nullable = false)
    private long xpAwarded = 0L;

    @Column(name = "item_awarded", length = 128)
    private String itemAwarded;

    @Column(name = "claimed_at", nullable = false, updatable = false)
    private Instant claimedAt = Instant.now();

    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public int getDayNumber() { return dayNumber; }
    public void setDayNumber(int dayNumber) { this.dayNumber = dayNumber; }
    public int getStreakCount() { return streakCount; }
    public void setStreakCount(int streakCount) { this.streakCount = streakCount; }
    public Reward getReward() { return reward; }
    public void setReward(Reward reward) { this.reward = reward; }
    public long getCoinsAwarded() { return coinsAwarded; }
    public void setCoinsAwarded(long coinsAwarded) { this.coinsAwarded = coinsAwarded; }
    public long getXpAwarded() { return xpAwarded; }
    public void setXpAwarded(long xpAwarded) { this.xpAwarded = xpAwarded; }
    public String getItemAwarded() { return itemAwarded; }
    public void setItemAwarded(String itemAwarded) { this.itemAwarded = itemAwarded; }
    public Instant getClaimedAt() { return claimedAt; }
}
