package com.example.oop_exercise_week11.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.oop_exercise_week11.R;
import com.example.oop_exercise_week11.model.Player;
import java.util.ArrayList;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.ViewHolder> {
    private List<Player> data;

    public PlayerAdapter(List<Player> data) {
        this.data = new ArrayList<>(data);
    }

    public void updateData(List<Player> newData) {
        this.data = new ArrayList<>(newData);
        notifyDataSetChanged();
    }

    public List<Player> getData() {
        return new ArrayList<>(data);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_player, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Player player = data.get(position);
        holder.name.setText("#" + player.getNumber() + "  " + player.getName());
        holder.subtitle.setText(player.getPosition() + " · " + player.getTeam());
        holder.detail.setText(player.getNationality() + " · Age " + player.getAge());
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
