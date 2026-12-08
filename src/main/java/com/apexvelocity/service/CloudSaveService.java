package com.apexvelocity.service;

import com.apexvelocity.dto.GarageDtos.CloudSaveRequest;
import com.apexvelocity.model.SavedGame;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.SavedGameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CloudSaveService {
    private final SavedGameRepository savedGameRepository;

    public CloudSaveService(SavedGameRepository savedGameRepository) {
        this.savedGameRepository = savedGameRepository;
    }

    public List<SavedGame> listSaves(Long userId) {
        return savedGameRepository.findByUserId(userId);
    }

    @Transactional
    public SavedGame upsertSave(User user, CloudSaveRequest req) {
        SavedGame sg = savedGameRepository.findByUserIdAndSlotName(user.getId(), req.slotName())
                .orElseGet(() -> {
                    SavedGame created = new SavedGame();
                    created.setUser(user);
                    created.setSlotName(req.slotName());
                    return created;
                });
        sg.setSaveData(req.saveData());
        sg.setChecksum(req.checksum());
        sg.setSaveVersion(sg.getSaveVersion() + 1);
        return savedGameRepository.save(sg);
    }
}
