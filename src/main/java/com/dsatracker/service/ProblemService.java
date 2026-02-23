package com.dsatracker.service;

import com.dsatracker.model.*;
import com.dsatracker.repository.ProblemRepository;
import com.dsatracker.repository.SubmissionRepository;
import com.dsatracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProblemService {

    private final ProblemRepository problemRepository;
    private final UserRepository userRepository;
    private final SubmissionRepository submissionRepository;

    public List<Problem> getProblemsByDifficulty(Difficulty difficulty) {
        return problemRepository.findByDifficulty(difficulty);
    }

    @Transactional
    public Submission submitAnswer(User user, Long problemId, String userAnswer) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new RuntimeException("Problem not found"));

        boolean isCorrect = problem.getCorrectAnswer().equalsIgnoreCase(userAnswer.trim());

        Submission submission = Submission.builder()
                .user(user)
                .problem(problem)
                .submissionTime(LocalDateTime.now())
                .isCorrect(isCorrect)
                .build();

        if (isCorrect) {
            updateUserProgress(user, problem.getXpPoints());
        }

        return submissionRepository.save(submission);
    }

    private void updateUserProgress(User user, int xpGained) {
        user.setTotalXp(user.getTotalXp() + xpGained);

        // Level calculation: 100 XP per level
        int newLevel = (int) (user.getTotalXp() / 100) + 1;
        user.setLevel(newLevel);

        // Streak logic
        LocalDate today = LocalDate.now();
        if (user.getLastSolvedDate() == null) {
            user.setCurrentStreak(1);
        } else if (user.getLastSolvedDate().equals(today.minusDays(1))) {
            user.setCurrentStreak(user.getCurrentStreak() + 1);
        } else if (!user.getLastSolvedDate().equals(today)) {
            user.setCurrentStreak(1);
        }

        if (user.getCurrentStreak() > user.getLongestStreak()) {
            user.setLongestStreak(user.getCurrentStreak());
        }

        user.setLastSolvedDate(today);
        userRepository.save(user);
    }
}
