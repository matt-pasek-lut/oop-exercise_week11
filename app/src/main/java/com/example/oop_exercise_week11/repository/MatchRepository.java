package com.example.oop_exercise_week11.repository;

import com.example.oop_exercise_week11.model.Match;
import java.util.List;

public class MatchRepository extends Repository<Match> {
    public List<Match> filterByTeam(String team) {
        return filter(match ->
                match.getHomeTeam().toLowerCase().contains(team.toLowerCase()) ||
                match.getAwayTeam().toLowerCase().contains(team.toLowerCase()));
    }
}
