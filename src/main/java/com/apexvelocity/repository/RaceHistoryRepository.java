package com.apexvelocity.repository;

import com.apexvelocity.model.RaceHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RaceHistoryRepository extends JpaRepository<RaceHistory, Long> {
    List<RaceHistory> findTop50ByUserIdOrderByRacedAtDesc(Long userId);
}
