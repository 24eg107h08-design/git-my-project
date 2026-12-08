package com.apexvelocity.service;

import com.apexvelocity.model.GameSettings;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.GameSettingsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SettingsService {
    private final GameSettingsRepository repository;

    public SettingsService(GameSettingsRepository repository) {
        this.repository = repository;
    }

    public String getSettings(User user) {
        return repository.findByUserId(user.getId())
                .map(settings -> settings.getSettingsJson())
                .orElse("{}");
    }

    @Transactional
    public GameSettings saveSettings(User user, String settingsJson) {
        GameSettings gs = repository.findByUserId(user.getId())
                .orElseGet(() -> {
                    GameSettings created = new GameSettings();
                    created.setUser(user);
                    return created;
                });
        gs.setSettingsJson(settingsJson);
        return repository.save(gs);
    }
}
