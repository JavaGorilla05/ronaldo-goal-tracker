package com.demo.ronaldo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "goals")
public class Goal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Date is required")
    @Column(name = "match_date")
    private LocalDate matchDate;

    @NotBlank(message = "Opponent is required")
    @Size(max = 100, message = "Opponent must be less than 100 characters")
    private String opponent;

    @NotBlank(message = "Competition is required")
    @Size(max = 50, message = "Competition must be less than 50 characters")
    private String competition;

    @NotBlank(message = "Match type is required")
    @Column(name = "match_type")
    @Size(max = 20, message = "Match type must be less than 20 characters")
    private String matchType;

    @Min(value = 1, message = "Goals must be at least 1")
    @Max(value = 10, message = "Goals cannot exceed 10")
    private Integer goals;

    @NotBlank(message = "Club/Country is required")
    @Size(max = 50, message = "Club/Country must be less than 50 characters")
    private String team;

    @Size(max = 500, message = "Notes must be less than 500 characters")
    private String notes;

    public Goal() {}

    public Goal(LocalDate matchDate, String opponent, String competition,
                String matchType, Integer goals, String team, String notes) {
        this.matchDate = matchDate;
        this.opponent = opponent;
        this.competition = competition;
        this.matchType = matchType;
        this.goals = goals;
        this.team = team;
        this.notes = notes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getMatchDate() { return matchDate; }
    public void setMatchDate(LocalDate matchDate) { this.matchDate = matchDate; }

    public String getOpponent() { return opponent; }
    public void setOpponent(String opponent) { this.opponent = opponent; }

    public String getCompetition() { return competition; }
    public void setCompetition(String competition) { this.competition = competition; }

    public String getMatchType() { return matchType; }
    public void setMatchType(String matchType) { this.matchType = matchType; }

    public Integer getGoals() { return goals; }
    public void setGoals(Integer goals) { this.goals = goals; }

    public String getTeam() { return team; }
    public void setTeam(String team) { this.team = team; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Goal goal = (Goal) o;
        return Objects.equals(id, goal.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Goal{" +
                "id=" + id +
                ", matchDate=" + matchDate +
                ", opponent='" + opponent + '\'' +
                ", competition='" + competition + '\'' +
                ", matchType='" + matchType + '\'' +
                ", goals=" + goals +
                ", team='" + team + '\'' +
                ", notes='" + notes + '\'' +
                '}';
    }
}
