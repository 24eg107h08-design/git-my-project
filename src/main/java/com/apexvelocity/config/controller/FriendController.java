package com.apexvelocity.controller;

import com.apexvelocity.dto.GarageDtos.FriendRequest;
import com.apexvelocity.model.Friend;
import com.apexvelocity.model.User;
import com.apexvelocity.service.FriendService;
import com.apexvelocity.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/friends")
@Tag(name = "Friends", description = "Friend requests and social lobby roster")
public class FriendController {
    private final FriendService friendService;
    private final UserService userService;

    public FriendController(FriendService friendService, UserService userService) {
        this.friendService = friendService;
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "List friends and pending requests")
    public ResponseEntity<List<Friend>> list(@AuthenticationPrincipal UserDetails principal) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(friendService.listFriends(user.getId()));
    }

    @PostMapping("/request")
    @Operation(summary = "Send friend request by username")
    public ResponseEntity<Friend> request(
            @AuthenticationPrincipal UserDetails principal,
            @Valid @RequestBody FriendRequest req) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(friendService.sendRequest(user, req.friendUsername()));
    }

    @PostMapping("/{requestId}/accept")
    @Operation(summary = "Accept a pending friend request")
    public ResponseEntity<Friend> accept(
            @AuthenticationPrincipal UserDetails principal,
            @PathVariable Long requestId) {
        User user = userService.getByUsername(principal.getUsername());
        return ResponseEntity.ok(friendService.acceptRequest(user, requestId));
    }
}
