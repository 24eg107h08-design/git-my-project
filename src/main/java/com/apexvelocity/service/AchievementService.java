package com.apexvelocity.service;

import com.apexvelocity.model.Achievement;
import com.apexvelocity.model.User;
import com.apexvelocity.model.UserAchievement;
import com.apexvelocity.repository.AchievementRepository;
import com.apexvelocity.repository.UserAchievementRepository;
import com.apexvelocity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
public class AchievementService {
    private final AchievementRepository achievementRepository;
    private final UserAchievementRepository userAchievementRepository;
    private final UserRepository userRepository;

    public AchievementService(
            AchievementRepository achievementRepository,
            UserAchievementRepository userAchievementRepository,
            UserRepository userRepository) {
        this.achievementRepository = achievementRepository;
        this.userAchievementRepository = userAchievementRepository;
        this.userRepository = userRepository;
    }

    public List<Achievement> listAll() {
        return achievementRepository.findAll();
    }

    public List<UserAchievement> getUserAchievements(Long userId) {
        return userAchievementRepository.findByUserId(userId);
    }

    @Transactional
    public void updateProgress(User user, String achievementCode, int absoluteProgress) {
        achievementRepository.findByCode(achievementCode).ifPresent(ach -> {
            UserAchievement ua = userAchievementRepository
                    .findByUserIdAndAchievementId(user.getId(), ach.getId())
                    .orElseGet(() -> {
                        UserAchievement created = new UserAchievement();
                        created.setUser(user);
                        created.setAchievement(ach);
                        return created;
                    });

            if (ua.isUnlocked()) return;

            ua.setProgress(Math.max(ua.getProgress(), absoluteProgress));
            if (ua.getProgress() >= ach.getTargetValue()) {
                ua.setUnlocked(true);
                ua.setUnlockedAt(Instant.now());
                user.setCoins(user.getCoins() + ach.getRewardCoins());
                user.setXp(user.getXp() + ach.getRewardXp());
                userRepository.save(user);
            }
            userAchievementRepository.save(ua);
        });
    }
}
