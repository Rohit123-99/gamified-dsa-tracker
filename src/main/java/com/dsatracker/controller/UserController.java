package com.dsatracker.controller;

import com.dsatracker.dto.UserStatsDTO;
import com.dsatracker.model.User;
import com.dsatracker.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Get user game statistics")
    @GetMapping("/{username}/stats")
    public ResponseEntity<UserStatsDTO> getStats(@PathVariable String username) {
        User user = userService.getUserStats(username);
        return ResponseEntity.ok(mapToStatsDTO(user));
    }

    @Operation(summary = "Get the global leaderboard")
    @GetMapping("/leaderboard")
    public ResponseEntity<List<UserStatsDTO>> getLeaderboard() {
        List<UserStatsDTO> leaderboard = userService.getLeaderboard().stream()
                .map(this::mapToStatsDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(leaderboard);
    }

    private UserStatsDTO mapToStatsDTO(User user) {
        return UserStatsDTO.builder()
                .username(user.getUsername())
                .totalXp(user.getTotalXp())
                .level(user.getLevel())
                .currentStreak(user.getCurrentStreak())
                .longestStreak(user.getLongestStreak())
                .build();
    }
}
