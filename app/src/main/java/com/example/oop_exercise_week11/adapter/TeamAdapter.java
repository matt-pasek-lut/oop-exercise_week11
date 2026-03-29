package com.example.oop_exercise_week11.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.oop_exercise_week11.R;
import com.example.oop_exercise_week11.model.Team;
import java.util.ArrayList;
import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.ViewHolder> {
    private List<Team> data;

    public TeamAdapter(List<Team> data) {
        this.data = new ArrayList<>(data);
    }

    public void updateData(List<Team> newData) {
        this.data = new ArrayList<>(newData);
        notifyDataSetChanged();
    }

    public List<Team> getData() {
        return new ArrayList<>(data);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_team, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Team team = data.get(position);
        holder.name.setText(team.getName());
        holder.subtitle.setText(team.getLeague() + " · " + team.getCountry());
        holder.detail.setText(team.getStadium() + " · Est. " + team.getFounded());
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, subtitle, detail;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.text_name);
            subtitle = itemView.findViewById(R.id.text_subtitle);
            detail = itemView.findViewById(R.id.text_detail);
        }
    }
}
