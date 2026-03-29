package com.example.oop_exercise_week11.model;

public class Team implements SoccerEntity {
    private final String name;
    private final String country;
    private final String league;
    private final String stadium;
    private final int founded;

    public Team(String name, String country, String league, String stadium, int founded) {
        if (name == null || name.isEmpty()) throw new IllegalArgumentException("Team name cannot be empty");
        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.founded = founded;
    }

    @Override public String getId() { return name; }
    @Override public String getName() { return name; }
    public String getCountry() { return country; }
    public String getLeague() { return league; }
    public String getStadium() { return stadium; }
    public int getFounded() { return founded; }
}
