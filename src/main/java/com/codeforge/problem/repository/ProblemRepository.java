package com.codeforge.problem.repository;

import com.codeforge.problem.entity.Problem;
import com.codeforge.problem.enums.Difficulty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProblemRepository extends JpaRepository<Problem, Long> {

    List<Problem> findByDifficulty(Difficulty difficulty);

}