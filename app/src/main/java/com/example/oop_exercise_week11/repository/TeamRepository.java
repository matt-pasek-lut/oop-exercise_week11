package com.example.oop_exercise_week11.repository;

import com.example.oop_exercise_week11.model.Team;
import java.util.List;

public class TeamRepository extends Repository<Team> {
    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().toLowerCase().contains(league.toLowerCase()));
    }
}
