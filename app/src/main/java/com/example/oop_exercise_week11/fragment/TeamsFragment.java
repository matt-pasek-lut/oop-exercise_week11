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
import com.example.oop_exercise_week11.adapter.TeamAdapter;
import com.example.oop_exercise_week11.data.DataProvider;
import com.example.oop_exercise_week11.iterator.TeamIterator;
import com.example.oop_exercise_week11.model.Team;
import com.example.oop_exercise_week11.repository.TeamRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TeamsFragment extends Fragment implements SoccerListFragment {
    private TeamAdapter adapter;
    private TeamRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        repository = new TeamRepository();
        DataProvider provider = new DataProvider();

        TeamIterator iterator = new TeamIterator(provider.createSampleTeams());
        while (iterator.hasNext()) {
            repository.add(iterator.next());
        }

        adapter = new TeamAdapter(repository.getAll());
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
        List<Team> byLeague = repository.filterByLeague(query);
        List<Team> byName = repository.filter(team ->
                team.getName().toLowerCase().contains(query.toLowerCase()) ||
                team.getCountry().toLowerCase().contains(query.toLowerCase()));
        byName.stream()
                .filter(t -> byLeague.stream().noneMatch(l -> l.getId().equals(t.getId())))
                .forEach(byLeague::add);
        adapter.updateData(byLeague);
    }

    @Override
    public void sort(String field) {
        if (adapter == null) return;
        List<Team> sorted = new ArrayList<>(adapter.getData());
        switch (field) {
            case "Name":
                sorted.sort(Comparator.comparing(Team::getName));
                break;
            case "Country":
                sorted.sort(Comparator.comparing(Team::getCountry));
                break;
            case "Founded":
                sorted.sort(Comparator.comparingInt(Team::getFounded));
                break;
        }
        adapter.updateData(sorted);
    }

    @Override
    public String[] getSortOptions() {
        return new String[]{"Name", "Country", "Founded"};
    }
}
