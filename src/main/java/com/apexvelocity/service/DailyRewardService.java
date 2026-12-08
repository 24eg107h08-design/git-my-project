package com.apexvelocity.service;

import com.apexvelocity.exception.BadRequestException;
import com.apexvelocity.model.DailyReward;
import com.apexvelocity.model.Reward;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.DailyRewardRepository;
import com.apexvelocity.repository.RewardRepository;
import com.apexvelocity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Random;

@Service
public class DailyRewardService {
    private final DailyRewardRepository dailyRewardRepository;
    private final RewardRepository rewardRepository;
    private final UserRepository userRepository;
    private final Random random = new Random();

    public DailyRewardService(
            DailyRewardRepository dailyRewardRepository,
            RewardRepository rewardRepository,
            UserRepository userRepository) {
        this.dailyRewardRepository = dailyRewardRepository;
        this.rewardRepository = rewardRepository;
        this.userRepository = userRepository;
    }

    public List<DailyReward> getClaimHistory(Long userId) {
        return dailyRewardRepository.findByUserIdOrderByClaimedAtDesc(userId);
    }

    @Transactional
    public DailyReward claimDaily(User user) {
        var latestOpt = dailyRewardRepository.findTopByUserIdOrderByClaimedAtDesc(user.getId());
        int nextDay = 1;
        int streak = 1;

        if (latestOpt.isPresent()) {
            DailyReward latest = latestOpt.get();
            Duration since = Duration.between(latest.getClaimedAt(), Instant.now());
            if (since.toHours() < 20) {
                throw new BadRequestException("Daily reward already claimed today");
            }
            if (since.toHours() <= 48) {
                streak = latest.getStreakCount() + 1;
                nextDay = (latest.getDayNumber() % 7) + 1;
            }
        }

        String rewardCode = "daily-day-" + nextDay;
        Reward reward = rewardRepository.findByCode(rewardCode).orElse(null);

        long coins = 1000L * nextDay;
        long xp = 250L * nextDay;
        String item = "Coins & XP Bundle";

        if (reward != null) {
            switch (reward.getRewardType()) {
                case COINS -> coins = Long.parseLong(reward.getRewardValue());
                case XP -> xp = Long.parseLong(reward.getRewardValue());
                case SKIN, VEHICLE -> item = reward.getRewardValue();
                case MYSTERY_BOX -> {
                    coins = 1500L + random.nextInt(5000);
                    xp = 500L + random.nextInt(1500);
                    item = "Mystery Box (" + coins + " Coins + " + xp + " XP)";
                }
            }
        }

        user.setCoins(user.getCoins() + coins);
        user.setXp(user.getXp() + xp);
        userRepository.save(user);

        DailyReward dr = new DailyReward();
        dr.setUser(user);
        dr.setDayNumber(nextDay);
        dr.setStreakCount(streak);
        dr.setReward(reward);
        dr.setCoinsAwarded(coins);
        dr.setXpAwarded(xp);
        dr.setItemAwarded(item);
        return dailyRewardRepository.save(dr);
    }
}
