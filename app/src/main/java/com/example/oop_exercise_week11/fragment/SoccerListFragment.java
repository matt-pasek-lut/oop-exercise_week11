package com.example.oop_exercise_week11.fragment;

public interface SoccerListFragment {
    void filter(String query);
    void sort(String field);
    String[] getSortOptions();
}
