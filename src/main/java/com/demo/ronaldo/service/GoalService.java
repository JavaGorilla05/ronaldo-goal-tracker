package com.demo.ronaldo.service;

import com.demo.ronaldo.dto.StatisticsDTO;
import com.demo.ronaldo.model.Goal;
import com.demo.ronaldo.repository.GoalRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class GoalService {
    @Autowired
    private GoalRepository goalRepository;

    public List<Goal> findAll() {
        return goalRepository.findAll();
    }

    public Goal findById(Long id) {
        return goalRepository.findById(id).orElse(null);
    }

    public Goal save(Goal goal) {
        return goalRepository.save(goal);
    }

    public void deleteById(Long id) {
        goalRepository.deleteById(id);
    }

    public List<Goal> findByOpponent(String opponent) {
        return goalRepository.findByOpponentContainingIgnoreCase(opponent);
    }

    public List<Goal> findByCompetition(String competition) {
        return goalRepository.findByCompetition(competition);
    }

    public List<Goal> findByTeam(String team) {
        return goalRepository.findByTeam(team);
    }

    public List<Goal> findByMatchType(String matchType) {
        return goalRepository.findByMatchType(matchType);
    }

    public List<Goal> findByDateRange(LocalDate startDate, LocalDate endDate) {
        return goalRepository.findByMatchDateBetween(startDate, endDate);
    }

    public StatisticsDTO getStatistics() {
        Long totalGoals = goalRepository.getTotalGoals() != null ? goalRepository.getTotalGoals() : 0L;

        Map<String, Long> goalsByCompetition = goalRepository.getGoalsByCompetition()
                .stream()
                .collect(Collectors.toMap(
                        arr -> (String) arr[0],
                        arr -> (Long) arr[1]
                ));

        Map<String, Long> goalsByTeam = goalRepository.getGoalsByTeam()
                .stream()
                .collect(Collectors.toMap(
                        arr -> (String) arr[0],
                        arr -> (Long) arr[1]
                ));

        Map<Integer, Long> goalsByYear = goalRepository.getGoalsByYear()
                .stream()
                .collect(Collectors.toMap(
                        arr -> (Integer) arr[0],
                        arr -> (Long) arr[1]
                ));

        List<StatisticsDTO.CompetitionStats> detailedStats = goalRepository.getGoalsByCompetition()
                .stream()
                .map(arr -> {
                    String competition = (String) arr[0];
                    Long goals = (Long) arr[1];
                    Long matches = goalRepository.findByCompetition(competition).stream().count();
                    return new StatisticsDTO.CompetitionStats(competition, goals, matches);
                })
                .collect(Collectors.toList());

        StatisticsDTO stats = new StatisticsDTO(totalGoals, goalsByCompetition, goalsByTeam, goalsByYear);
        stats.setDetailedCompetitionStats(detailedStats);

        return stats;
    }

    public StatisticsDTO getStatisticsForPeriod(LocalDate startDate, LocalDate endDate) {
        Long totalGoals = goalRepository.getTotalGoalsBetweenDates(startDate, endDate);
        if (totalGoals == null) totalGoals = 0L;

        List<Goal> goalsInPeriod = goalRepository.findByMatchDateBetween(startDate, endDate);

        Map<String, Long> goalsByCompetition = goalsInPeriod.stream()
                .collect(Collectors.groupingBy(Goal::getCompetition,
                        Collectors.summingLong(Goal::getGoals)));

        Map<String, Long> goalsByTeam = goalsInPeriod.stream()
                .collect(Collectors.groupingBy(Goal::getTeam,
                        Collectors.summingLong(Goal::getGoals)));

        Map<Integer, Long> goalsByYear = goalsInPeriod.stream()
                .collect(Collectors.groupingBy(goal -> goal.getMatchDate().getYear(),
                        Collectors.summingLong(Goal::getGoals)));

        return new StatisticsDTO(totalGoals, goalsByCompetition, goalsByTeam, goalsByYear);
    }
}
