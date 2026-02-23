package com.dsatracker.controller;

import com.dsatracker.dto.ProblemDTO;
import com.dsatracker.dto.SubmissionRequestDTO;
import com.dsatracker.model.Difficulty;
import com.dsatracker.model.Submission;
import com.dsatracker.model.User;
import com.dsatracker.service.ProblemService;
import com.dsatracker.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/problems")
@RequiredArgsConstructor
public class ProblemController {

    private final ProblemService problemService;
    private final UserService userService;

    @Operation(summary = "Get available problems by difficulty")
    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<ProblemDTO>> getByDifficulty(@PathVariable Difficulty difficulty) {
        List<ProblemDTO> problems = problemService.getProblemsByDifficulty(difficulty).stream()
                .map(p -> ProblemDTO.builder()
                        .id(p.getId())
                        .title(p.getTitle())
                        .problemStatement(p.getProblemStatement())
                        .difficulty(p.getDifficulty())
                        .xpPoints(p.getXpPoints())
                        .build())
                .collect(Collectors.toList());
        return ResponseEntity.ok(problems);
    }

    @Operation(summary = "Submit an answer for verification")
    @PostMapping("/{id}/submit")
    public ResponseEntity<Submission> submitAnswer(@PathVariable Long id, @RequestBody SubmissionRequestDTO request) {
        User user = userService.getUserStats(request.getUsername());
        Submission submission = problemService.submitAnswer(user, id, request.getAnswer());
        return ResponseEntity.ok(submission);
    }
}
