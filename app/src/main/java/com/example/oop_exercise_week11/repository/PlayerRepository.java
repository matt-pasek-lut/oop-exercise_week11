package com.example.oop_exercise_week11.repository;

import com.example.oop_exercise_week11.model.Player;
import java.util.List;

public class PlayerRepository extends Repository<Player> {
    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().toLowerCase().contains(team.toLowerCase()));
    }
}
