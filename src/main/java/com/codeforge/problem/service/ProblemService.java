package com.codeforge.problem.service;

import com.codeforge.problem.dto.ProblemRequest;
import com.codeforge.problem.dto.ProblemResponse;
import com.codeforge.problem.entity.Problem;
import com.codeforge.problem.exception.ProblemNotFoundException;
import com.codeforge.problem.repository.ProblemRepository;
import com.codeforge.problem.enums.Difficulty;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

@Service
public class ProblemService {

    private final ProblemRepository problemRepository;

    public ProblemService(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    // 1. Create Problem
    public ProblemResponse createProblem(ProblemRequest request) {

        Problem problem = new Problem();

        problem.setTitle(request.getTitle());
        problem.setDescription(request.getDescription());
        problem.setDifficulty(request.getDifficulty());
        problem.setInputFormat(request.getInputFormat());
        problem.setOutputFormat(request.getOutputFormat());
        problem.setConstraints(request.getConstraints());
        problem.setSampleInput(request.getSampleInput());
        problem.setSampleOutput(request.getSampleOutput());
        problem.setExplanation(request.getExplanation());

        Problem savedProblem = problemRepository.save(problem);

        return convertToResponse(savedProblem);
    }

    // 2. Get All Problems
    public List<ProblemResponse> getAllProblems() {

        List<Problem> problems = problemRepository.findAll();

        List<ProblemResponse> responses = new ArrayList<>();

        for (Problem problem : problems) {
            responses.add(convertToResponse(problem));
        }

        return responses;
    }

    // 3. Get Problem By ID
    public ProblemResponse getProblemById(Long id) {

        Problem problem = problemRepository.findById(id)
                .orElseThrow(() ->
                        new ProblemNotFoundException(
                                "Problem not found with ID: " + id
                        )
                );

        return convertToResponse(problem);
    }

    // 4. Update Problem
    public ProblemResponse updateProblem(Long id, ProblemRequest request) {

        Problem problem = problemRepository.findById(id)
                .orElseThrow(() ->
                        new ProblemNotFoundException(
                                "Problem not found with ID: " + id
                        )
                );

        problem.setTitle(request.getTitle());
        problem.setDescription(request.getDescription());
        problem.setDifficulty(request.getDifficulty());
        problem.setInputFormat(request.getInputFormat());
        problem.setOutputFormat(request.getOutputFormat());
        problem.setConstraints(request.getConstraints());
        problem.setSampleInput(request.getSampleInput());
        problem.setSampleOutput(request.getSampleOutput());
        problem.setExplanation(request.getExplanation());

        Problem updatedProblem = problemRepository.save(problem);

        return convertToResponse(updatedProblem);
    }

    // 5. Delete Problem
    public void deleteProblem(Long id) {

        Problem problem = problemRepository.findById(id)
                .orElseThrow(() ->
                        new ProblemNotFoundException(
                                "Problem not found with ID: " + id
                        )
                );

        problemRepository.delete(problem);
    }

    // 6. Get Problems By Difficulty
    public List<ProblemResponse> getProblemsByDifficulty(Difficulty difficulty) {

        List<Problem> problems =
                problemRepository.findByDifficulty(difficulty);

        List<ProblemResponse> responses = new ArrayList<>();

        for (Problem problem : problems) {
            responses.add(convertToResponse(problem));
        }

        return responses;
    }

    // 7. Convert Entity To Response DTO
    private ProblemResponse convertToResponse(Problem problem) {

        ProblemResponse response = new ProblemResponse();

        response.setId(problem.getId());
        response.setTitle(problem.getTitle());
        response.setDescription(problem.getDescription());
        response.setDifficulty(problem.getDifficulty());
        response.setInputFormat(problem.getInputFormat());
        response.setOutputFormat(problem.getOutputFormat());
        response.setConstraints(problem.getConstraints());
        response.setSampleInput(problem.getSampleInput());
        response.setSampleOutput(problem.getSampleOutput());
        response.setExplanation(problem.getExplanation());

        return response;
    }
}