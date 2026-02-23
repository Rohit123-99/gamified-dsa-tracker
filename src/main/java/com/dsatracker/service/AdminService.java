package com.dsatracker.service;

import com.dsatracker.model.Difficulty;
import com.dsatracker.model.Problem;
import com.dsatracker.repository.ProblemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final ProblemRepository problemRepository;

    public Problem createProblem(String title, String statement, String answer, Difficulty difficulty, Integer xp) {
        Problem problem = Problem.builder()
                .title(title)
                .problemStatement(statement)
                .correctAnswer(answer)
                .difficulty(difficulty)
                .xpPoints(xp)
                .dateCreated(LocalDate.now())
                .build();
        return problemRepository.save(problem);
    }

    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }
}
