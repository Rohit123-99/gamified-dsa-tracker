package com.dsatracker.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserStatsDTO {
    private String username;
    private Long totalXp;
    private Integer level;
    private Integer currentStreak;
    private Integer longestStreak;
}
