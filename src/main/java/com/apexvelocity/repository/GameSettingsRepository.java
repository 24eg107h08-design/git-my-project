package com.apexvelocity.repository;

import com.apexvelocity.model.GameSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GameSettingsRepository extends JpaRepository<GameSettings, Long> {
    Optional<GameSettings> findByUserId(Long userId);
}
