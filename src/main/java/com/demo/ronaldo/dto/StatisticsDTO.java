package com.demo.ronaldo.dto;

import java.util.List;
import java.util.Map;

public class StatisticsDTO {
    private Long totalGoals;
    private Map<String, Long> goalsByCompetition;
    private Map<String, Long> goalsByTeam;
    private Map<Integer, Long> goalsByYear;
    private List<CompetitionStats> detailedCompetitionStats;


    public StatisticsDTO() {}

    public StatisticsDTO(Long totalGoals, Map<String, Long> goalsByCompetition,
                         Map<String, Long> goalsByTeam, Map<Integer, Long> goalsByYear) {
        this.totalGoals = totalGoals;
        this.goalsByCompetition = goalsByCompetition;
        this.goalsByTeam = goalsByTeam;
        this.goalsByYear = goalsByYear;
    }

    public Long getTotalGoals() { return totalGoals; }
    public void setTotalGoals(Long totalGoals) { this.totalGoals = totalGoals; }

    public Map<String, Long> getGoalsByCompetition() { return goalsByCompetition; }
    public void setGoalsByCompetition(Map<String, Long> goalsByCompetition) { this.goalsByCompetition = goalsByCompetition; }

    public Map<String, Long> getGoalsByTeam() { return goalsByTeam; }
    public void setGoalsByTeam(Map<String, Long> goalsByTeam) { this.goalsByTeam = goalsByTeam; }

    public Map<Integer, Long> getGoalsByYear() { return goalsByYear; }
    public void setGoalsByYear(Map<Integer, Long> goalsByYear) { this.goalsByYear = goalsByYear; }

    public List<CompetitionStats> getDetailedCompetitionStats() { return detailedCompetitionStats; }
    public void setDetailedCompetitionStats(List<CompetitionStats> detailedCompetitionStats) { this.detailedCompetitionStats = detailedCompetitionStats; }


    public static class CompetitionStats {
        private String competition;
        private Long totalGoals;
        private Long matches;
        private Double averageGoals;

        public CompetitionStats(String competition, Long totalGoals, Long matches) {
            this.competition = competition;
            this.totalGoals = totalGoals;
            this.matches = matches;
            this.averageGoals = matches > 0 ? (double) totalGoals / matches : 0.0;
        }

        public String getCompetition() { return competition; }
        public Long getTotalGoals() { return totalGoals; }
        public Long getMatches() { return matches; }
        public Double getAverageGoals() { return averageGoals; }
    }
}
