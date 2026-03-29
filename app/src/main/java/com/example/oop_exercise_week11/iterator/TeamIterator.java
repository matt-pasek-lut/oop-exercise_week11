package com.example.oop_exercise_week11.iterator;

import com.example.oop_exercise_week11.model.Team;
import java.util.List;
import java.util.NoSuchElementException;

public class TeamIterator implements CustomIterator<Team> {
    private final List<Team> teams;
    private int index = 0;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return index < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) throw new NoSuchElementException("No more teams");
        return teams.get(index++);
    }
}
