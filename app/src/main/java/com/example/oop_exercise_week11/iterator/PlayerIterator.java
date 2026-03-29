package com.example.oop_exercise_week11.iterator;

import com.example.oop_exercise_week11.model.Player;
import java.util.List;
import java.util.NoSuchElementException;

public class PlayerIterator implements CustomIterator<Player> {
    private final List<Player> players;
    private int index = 0;

    public PlayerIterator(List<Player> players) {
        this.players = players;
    }

    @Override
    public boolean hasNext() {
        return index < players.size();
    }

    @Override
    public Player next() {
        if (!hasNext()) throw new NoSuchElementException("No more players");
        return players.get(index++);
    }
}
