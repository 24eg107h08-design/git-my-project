package com.apexvelocity.repository;

import com.apexvelocity.model.LeaderboardEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LeaderboardRepository extends JpaRepository<LeaderboardEntry, Long> {
    List<LeaderboardEntry> findTop50ByTrackCodeAndPeriodTypeOrderByBestTimeMsAsc(
            String trackCode, LeaderboardEntry.PeriodType periodType);
    List<LeaderboardEntry> findTop50ByPeriodTypeOrderByScoreDesc(LeaderboardEntry.PeriodType periodType);
}
