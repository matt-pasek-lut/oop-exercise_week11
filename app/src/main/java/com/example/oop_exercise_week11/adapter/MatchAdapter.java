package com.example.oop_exercise_week11.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.oop_exercise_week11.R;
import com.example.oop_exercise_week11.model.Match;
import java.util.ArrayList;
import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {
    private List<Match> data;

    public MatchAdapter(List<Match> data) {
        this.data = new ArrayList<>(data);
    }

    public void updateData(List<Match> newData) {
        this.data = new ArrayList<>(newData);
        notifyDataSetChanged();
    }

    public List<Match> getData() {
        return new ArrayList<>(data);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_match, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Match match = data.get(position);
        holder.name.setText(match.getHomeTeam() + " vs " + match.getAwayTeam());
        holder.score.setText(match.getScore());
        holder.subtitle.setText(match.getLeague() + " · " + match.getDate());
        holder.detail.setText(match.getStadium());
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, score, subtitle, detail;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.text_name);
            score = itemView.findViewById(R.id.text_score);
            subtitle = itemView.findViewById(R.id.text_subtitle);
            detail = itemView.findViewById(R.id.text_detail);
        }
    }
}
