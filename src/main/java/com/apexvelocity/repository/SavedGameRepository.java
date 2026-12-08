package com.apexvelocity.repository;

import com.apexvelocity.model.SavedGame;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface SavedGameRepository extends JpaRepository<SavedGame, Long> {
    List<SavedGame> findByUserId(Long userId);
    Optional<SavedGame> findByUserIdAndSlotName(Long userId, String slotName);
}
