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
import com.example.oop_exercise_week11.adapter.PlayerAdapter;
import com.example.oop_exercise_week11.data.DataProvider;
import com.example.oop_exercise_week11.iterator.PlayerIterator;
import com.example.oop_exercise_week11.model.Player;
import com.example.oop_exercise_week11.repository.PlayerRepository;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PlayersFragment extends Fragment implements SoccerListFragment {
    private PlayerAdapter adapter;
    private PlayerRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        repository = new PlayerRepository();
        DataProvider provider = new DataProvider();

        PlayerIterator iterator = new PlayerIterator(provider.createSamplePlayers());
        while (iterator.hasNext()) {
            repository.add(iterator.next());
        }

        adapter = new PlayerAdapter(repository.getAll());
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
        List<Player> byTeam = repository.filterByTeam(query);
        List<Player> byOther = repository.filter(player ->
                player.getName().toLowerCase().contains(query.toLowerCase()) ||
                player.getPosition().toLowerCase().contains(query.toLowerCase()) ||
                player.getNationality().toLowerCase().contains(query.toLowerCase()));
        byOther.stream()
                .filter(p -> byTeam.stream().noneMatch(t -> t.getId().equals(p.getId())))
                .forEach(byTeam::add);
        adapter.updateData(byTeam);
    }

    @Override
    public void sort(String field) {
        if (adapter == null) return;
        List<Player> sorted = new ArrayList<>(adapter.getData());
        switch (field) {
            case "Name":
                sorted.sort(Comparator.comparing(Player::getName));
                break;
            case "Position":
                sorted.sort(Comparator.comparing(Player::getPosition));
                break;
            case "Age":
                sorted.sort(Comparator.comparingInt(Player::getAge));
                break;
            case "Number":
                sorted.sort(Comparator.comparingInt(Player::getNumber));
                break;
        }
        adapter.updateData(sorted);
    }

    @Override
    public String[] getSortOptions() {
        return new String[]{"Name", "Position", "Age", "Number"};
    }
}
