package com.dsatracker.controller;

import com.dsatracker.dto.ProblemDTO;
import com.dsatracker.model.Problem;
import com.dsatracker.service.AdminService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @Operation(summary = "Admins can add new DSA problems")
    @PostMapping("/problems")
    public ResponseEntity<Problem> addProblem(@RequestBody ProblemDTO request) {
        return ResponseEntity.ok(adminService.createProblem(
                request.getTitle(),
                request.getProblemStatement(),
                request.getAnswer(),
                request.getDifficulty(),
                request.getXpPoints()));
    }

    @Operation(summary = "Get all problems for management")
    @GetMapping("/problems")
    public ResponseEntity<List<Problem>> getAll() {
        return ResponseEntity.ok(adminService.getAllProblems());
    }
}
