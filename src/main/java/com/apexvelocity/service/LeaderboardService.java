package com.apexvelocity.service;

import com.apexvelocity.model.Friend;
import com.apexvelocity.model.LeaderboardEntry;
import com.apexvelocity.model.User;
import com.apexvelocity.repository.FriendRepository;
import com.apexvelocity.repository.LeaderboardRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class LeaderboardService {
    private final LeaderboardRepository leaderboardRepository;
    private final FriendRepository friendRepository;

    public LeaderboardService(LeaderboardRepository leaderboardRepository, FriendRepository friendRepository) {
        this.leaderboardRepository = leaderboardRepository;
        this.friendRepository = friendRepository;
    }

    public List<LeaderboardEntry> getByTrackAndPeriod(String trackCode, LeaderboardEntry.PeriodType period) {
        return leaderboardRepository.findTop50ByTrackCodeAndPeriodTypeOrderByBestTimeMsAsc(trackCode, period);
    }

    public List<LeaderboardEntry> getOverallRankings(LeaderboardEntry.PeriodType period) {
        return leaderboardRepository.findTop50ByPeriodTypeOrderByScoreDesc(period);
    }

    public List<LeaderboardEntry> getFriendsRankings(User user) {
        Set<Long> friendIds = friendRepository.findByUserIdOrFriendId(user.getId(), user.getId()).stream()
                .filter(f -> f.getStatus() == Friend.Status.ACCEPTED)
                .map(f -> f.getUser().getId().equals(user.getId()) ? f.getFriend().getId() : f.getUser().getId())
                .collect(Collectors.toSet());
        friendIds.add(user.getId());

        return leaderboardRepository.findTop50ByPeriodTypeOrderByScoreDesc(LeaderboardEntry.PeriodType.GLOBAL)
                .stream()
                .filter(e -> friendIds.contains(e.getUser().getId()))
                .toList();
    }
}
