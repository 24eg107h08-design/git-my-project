package com.apexvelocity.service;

import com.apexvelocity.exception.BadRequestException;
import com.apexvelocity.exception.ResourceNotFoundException;
import com.apexvelocity.model.Friend;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.FriendRepository;
import com.apexvelocity.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class FriendService {
    private final FriendRepository friendRepository;
    private final UserRepository userRepository;

    public FriendService(FriendRepository friendRepository, UserRepository userRepository) {
        this.friendRepository = friendRepository;
        this.userRepository = userRepository;
    }

    public List<Friend> listFriends(Long userId) {
        return friendRepository.findByUserIdOrFriendId(userId, userId);
    }

    @Transactional
    public Friend sendRequest(User user, String friendUsername) {
        User target = userRepository.findByUsername(friendUsername)
                .orElseThrow(() -> new ResourceNotFoundException("Player not found: " + friendUsername));
        if (target.getId().equals(user.getId())) {
            throw new BadRequestException("Cannot add yourself as a friend");
        }
        if (friendRepository.findByUserIdAndFriendId(user.getId(), target.getId()).isPresent()) {
            throw new BadRequestException("Friend request already exists");
        }

        Friend f = new Friend();
        f.setUser(user);
        f.setFriend(target);
        f.setStatus(Friend.Status.PENDING);
        return friendRepository.save(f);
    }

    @Transactional
    public Friend acceptRequest(User user, long requestId) {
        Friend f = friendRepository.findById(requestId)
                .orElseThrow(() -> new ResourceNotFoundException("Friend request not found"));
        if (!f.getFriend().getId().equals(user.getId())) {
            throw new BadRequestException("Only the recipient can accept this request");
        }
        f.setStatus(Friend.Status.ACCEPTED);
        return friendRepository.save(f);
    }
}
