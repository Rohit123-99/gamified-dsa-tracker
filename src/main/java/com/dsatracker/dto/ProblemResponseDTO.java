package com.dsatracker.dto;

import com.dsatracker.model.Difficulty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class ProblemResponseDTO {
    private Long id;
    private String title;
    private Difficulty difficulty;
    private LocalDate dateSolved;
}
