package com.demo.ronaldo.repository;

import com.demo.ronaldo.model.Goal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface GoalRepository extends JpaRepository<Goal, Long> {
    List<Goal> findByMatchDate(LocalDate matchDate);

    List<Goal> findByOpponentContainingIgnoreCase(String opponent);

    List<Goal> findByCompetition(String competition);

    List<Goal> findByTeam(String team);

    List<Goal> findByMatchType(String matchType);

    List<Goal> findByMatchDateBetween(LocalDate startDate, LocalDate endDate);

    @Query("SELECT SUM(g.goals) FROM Goal g")
    Long getTotalGoals();

    @Query("SELECT SUM(g.goals) FROM Goal g WHERE g.matchDate BETWEEN :startDate AND :endDate")
    Long getTotalGoalsBetweenDates(@Param("startDate") LocalDate startDate,
                                   @Param("endDate") LocalDate endDate);
    @Query("SELECT g.competition, SUM(g.goals) FROM Goal g GROUP BY g.competition")
    List<Object[]> getGoalsByCompetition();

    @Query("SELECT g.team, SUM(g.goals) FROM Goal g GROUP BY g.team")
    List<Object[]> getGoalsByTeam();

    @Query("SELECT YEAR(g.matchDate), SUM(g.goals) FROM Goal g GROUP BY YEAR(g.matchDate) ORDER BY YEAR(g.matchDate)")
    List<Object[]> getGoalsByYear();
}
