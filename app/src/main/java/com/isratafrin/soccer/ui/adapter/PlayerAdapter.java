package com.isratafrin.soccer.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.isratafrin.soccer.R;
import com.isratafrin.soccer.model.Player;

import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {

    private List<Player> players;
    private TeamAdapter.OnItemClickListener<Player> clickListener;

    public PlayerAdapter(List<Player> players) {
        this.players = players;
    }

    public void setOnItemClickListener(TeamAdapter.OnItemClickListener<Player> listener) {
        this.clickListener = listener;
    }

    public void updateData(List<Player> newPlayers) {
        this.players = newPlayers;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player = players.get(position);
        holder.playerName.setText("#" + player.getJerseyNumber() + " " + player.getName());
        holder.playerDetails.setText(
                player.getPosition() + " • " + player.getTeam()
                        + " • Age " + player.getAge()
                        + " • " + player.getCountry()
        );
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) clickListener.onItemClick(player);
        });
    }

    @Override
    public int getItemCount() { return players.size(); }

    static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView playerName, playerDetails;
        PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            playerName = itemView.findViewById(R.id.playerName);
            playerDetails = itemView.findViewById(R.id.playerDetails);
        }
    }
}
