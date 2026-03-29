package com.example.oop_exercise_week11.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.oop_exercise_week11.R;
import com.example.oop_exercise_week11.adapter.MatchAdapter;
import com.example.oop_exercise_week11.data.DataProvider;
import com.example.oop_exercise_week11.model.Match;
import com.example.oop_exercise_week11.repository.MatchRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MatchesFragment extends Fragment implements SoccerListFragment {
    private MatchAdapter adapter;
    private MatchRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        repository = new MatchRepository();
        DataProvider provider = new DataProvider();
        provider.createSampleMatches().forEach(match -> repository.add(match));

        adapter = new MatchAdapter(repository.getAll());
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void filter(String query) {
        if (repository == null || adapter == null) return;
        if (query.isEmpty()) {
            adapter.updateData(repository.getAll());
            return;
        }
        List<Match> byTeam = repository.filterByTeam(query);
        List<Match> byLeague = repository.filter(match ->
                match.getLeague().toLowerCase().contains(query.toLowerCase()));
        byLeague.stream()
                .filter(m -> byTeam.stream().noneMatch(t -> t.getId().equals(m.getId())))
                .forEach(byTeam::add);
        adapter.updateData(byTeam);
    }

    @Override
    public void sort(String field) {
        if (adapter == null) return;
        List<Match> sorted = new ArrayList<>(adapter.getData());
        switch (field) {
            case "Date":
                sorted.sort((a, b) -> b.getDate().compareTo(a.getDate()));
                break;
            case "League":
                sorted.sort(Comparator.comparing(Match::getLeague));
                break;
            case "Home Team":
                sorted.sort(Comparator.comparing(Match::getHomeTeam));
                break;
        }
        adapter.updateData(sorted);
    }

    @Override
    public String[] getSortOptions() {
        return new String[]{"Date", "League", "Home Team"};
    }
}
