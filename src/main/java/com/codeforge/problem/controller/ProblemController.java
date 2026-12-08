package com.codeforge.problem.controller;

import com.codeforge.problem.dto.ProblemRequest;
import com.codeforge.problem.dto.ProblemResponse;
import com.codeforge.problem.enums.Difficulty;
import com.codeforge.problem.service.ProblemService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/problems")
public class ProblemController {

    private final ProblemService problemService;

    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    // 1. Create Problem
    @PostMapping
    public ProblemResponse createProblem(@RequestBody ProblemRequest request) {
        return problemService.createProblem(request);
    }

    // 2. Get All Problems
    @GetMapping
    public List<ProblemResponse> getAllProblems() {
        return problemService.getAllProblems();
    }

    // 3. Get Problem By ID
    @GetMapping("/{id}")
    public ProblemResponse getProblemById(@PathVariable Long id) {
        return problemService.getProblemById(id);
    }

    // 4. Update Problem
    @PutMapping("/{id}")
    public ProblemResponse updateProblem(
            @PathVariable Long id,
            @RequestBody ProblemRequest request) {

        return problemService.updateProblem(id, request);
    }

    // 5. Delete Problem
    @DeleteMapping("/{id}")
    public String deleteProblem(@PathVariable Long id) {

        problemService.deleteProblem(id);

        return "Problem deleted successfully";
    }

    // 6. Get Problems By Difficulty
    @GetMapping("/difficulty/{difficulty}")
    public List<ProblemResponse> getProblemsByDifficulty(
            @PathVariable Difficulty difficulty) {

        return problemService.getProblemsByDifficulty(difficulty);
    }
}
