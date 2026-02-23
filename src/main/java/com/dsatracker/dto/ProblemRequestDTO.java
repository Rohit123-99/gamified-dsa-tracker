package com.dsatracker.dto;

import com.dsatracker.model.Difficulty;
import lombok.Data;

@Data
public class ProblemRequestDTO {
    private String title;
    private Difficulty difficulty;
    private String username;
}
