package com.dsatracker.repository;

import com.dsatracker.model.Submission;
import com.dsatracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByUserOrderBySubmissionTimeDesc(User user);

    boolean existsByUserAndProblemAndIsCorrect(User user, com.dsatracker.model.Problem problem, Boolean isCorrect);
}
