package com.apexvelocity.repository;

import com.apexvelocity.model.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FriendRepository extends JpaRepository<Friend, Long> {
    List<Friend> findByUserIdOrFriendId(Long userId, Long friendId);
    Optional<Friend> findByUserIdAndFriendId(Long userId, Long friendId);
}
