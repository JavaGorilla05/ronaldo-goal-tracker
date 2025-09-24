package com.demo.ronaldo.csv;

import com.demo.ronaldo.model.Goal;
import com.demo.ronaldo.repository.GoalRepository;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class CsvDataLoader implements CommandLineRunner {
    @Autowired
    private GoalRepository goalRepository;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public void run(String... args) throws Exception {
        loadGoalsFromCsv();
    }

    private void loadGoalsFromCsv() {
        try {
            ClassPathResource resource = new ClassPathResource("ronaldo_goals.csv");
            CSVReader reader = new CSVReader(new FileReader(resource.getFile()));
            List<String[]> records = reader.readAll();


            for (int i = 1; i < records.size(); i++) {
                String[] record = records.get(i);
                if (record.length >= 6) {
                    Goal goal = new Goal();
                    goal.setMatchDate(LocalDate.parse(record[0], DATE_FORMATTER));
                    goal.setOpponent(record[1]);
                    goal.setCompetition(record[2]);
                    goal.setMatchType(record[3]);
                    goal.setGoals(Integer.parseInt(record[4]));
                    goal.setTeam(record[5]);
                    goal.setNotes(record.length > 6 ? record[6] : "");

                    goalRepository.save(goal);
                }
            }

            reader.close();
            System.out.println("Goals data loaded successfully from CSV");

        } catch (IOException | CsvException e) {
            System.out.println("Error loading CSV data: " + e.getMessage());
        }
    }
}
