package com.apexvelocity.service;

import com.apexvelocity.exception.ResourceNotFoundException;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + username));
    }

    @Transactional
    public User updateProfile(User user, String avatarId, Boolean twoFactorEnabled) {
        User nonNullUser = Objects.requireNonNull(user, "user");
        if (avatarId != null && !avatarId.isBlank()) {
            nonNullUser.setAvatarId(avatarId.trim());
        }
        if (twoFactorEnabled != null) {
            nonNullUser.setTwoFactorEnabled(twoFactorEnabled);
        }
        return userRepository.save(nonNullUser);
    }
}
