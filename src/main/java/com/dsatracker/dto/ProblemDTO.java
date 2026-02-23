package com.dsatracker.dto;

import com.dsatracker.model.Difficulty;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProblemDTO {
    private Long id;
    private String title;
    private String problemStatement;
    private String answer;
    private Difficulty difficulty;
    private Integer xpPoints;
}
