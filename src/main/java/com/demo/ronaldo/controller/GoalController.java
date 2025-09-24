package com.demo.ronaldo.controller;

import com.demo.ronaldo.dto.StatisticsDTO;
import com.demo.ronaldo.model.Goal;
import com.demo.ronaldo.service.GoalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/goals")
@CrossOrigin(origins = "*")
public class GoalController {
    @Autowired
    private GoalService goalService;

    @GetMapping
    public ResponseEntity<List<Goal>> getAllGoals() {
        List<Goal> goals = goalService.findAll();
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Goal> getGoalById(@PathVariable Long id) {
        Goal goal = goalService.findById(id);
        if (goal != null) {
            return ResponseEntity.ok(goal);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Goal> createGoal(@Valid @RequestBody Goal goal) {
        Goal savedGoal = goalService.save(goal);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedGoal);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Goal> updateGoal(@PathVariable Long id, @Valid @RequestBody Goal goalDetails) {
        Goal existingGoal = goalService.findById(id);
        if (existingGoal == null) {
            return ResponseEntity.notFound().build();
        }
        existingGoal.setMatchDate(goalDetails.getMatchDate());
        existingGoal.setOpponent(goalDetails.getOpponent());
        existingGoal.setCompetition(goalDetails.getCompetition());
        existingGoal.setMatchType(goalDetails.getMatchType());
        existingGoal.setGoals(goalDetails.getGoals());
        existingGoal.setTeam(goalDetails.getTeam());
        existingGoal.setNotes(goalDetails.getNotes());

        Goal updatedGoal = goalService.save(existingGoal);
        return ResponseEntity.ok(updatedGoal);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable Long id) {
        Goal goal = goalService.findById(id);
        if (goal == null) {
            return ResponseEntity.notFound().build();
        }
        goalService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/opponent")
    public ResponseEntity<List<Goal>> getGoalsByOpponent(@RequestParam String opponent) {
        List<Goal> goals = goalService.findByOpponent(opponent);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/search/competition")
    public ResponseEntity<List<Goal>> getGoalsByCompetition(@RequestParam String competition) {
        List<Goal> goals = goalService.findByCompetition(competition);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/search/team")
    public ResponseEntity<List<Goal>> getGoalsByTeam(@RequestParam String team) {
        List<Goal> goals = goalService.findByTeam(team);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/search/match-type")
    public ResponseEntity<List<Goal>> getGoalsByMatchType(@RequestParam String matchType) {
        List<Goal> goals = goalService.findByMatchType(matchType);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/search/date-range")
    public ResponseEntity<List<Goal>> getGoalsByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<Goal> goals = goalService.findByDateRange(startDate, endDate);
        return ResponseEntity.ok(goals);
    }

    @GetMapping("/statistics")
    public ResponseEntity<StatisticsDTO> getStatistics() {
        StatisticsDTO statistics = goalService.getStatistics();
        return ResponseEntity.ok(statistics);
    }

    @GetMapping("/statistics/period")
    public ResponseEntity<StatisticsDTO> getStatisticsForPeriod(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        StatisticsDTO statistics = goalService.getStatisticsForPeriod(startDate, endDate);
        return ResponseEntity.ok(statistics);
    }
}
