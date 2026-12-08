package com.apexvelocity.repository;

import com.apexvelocity.model.DailyReward;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DailyRewardRepository extends JpaRepository<DailyReward, Long> {
    Optional<DailyReward> findTopByUserIdOrderByClaimedAtDesc(Long userId);
    List<DailyReward> findByUserIdOrderByClaimedAtDesc(Long userId);
}
