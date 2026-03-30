package com.isratafrin.soccer.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.isratafrin.soccer.R;
import com.isratafrin.soccer.model.Team;

import java.util.List;

/**
 * =====================================================
 * TeamAdapter — Connects team data to UI card items
 * =====================================================
 *
 * For EACH team in the list, it creates a card
 * and fills in the name and details.
 */
public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {

    private List<Team> teams;
    private OnItemClickListener<Team> clickListener;

    // Functional interface for LAMBDA click handlers
    public interface OnItemClickListener<T> {
        void onItemClick(T item);
    }

    public TeamAdapter(List<Team> teams) {
        this.teams = teams;
    }

    public void setOnItemClickListener(OnItemClickListener<Team> listener) {
        this.clickListener = listener;
    }

    public void updateData(List<Team> newTeams) {
        this.teams = newTeams;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team team = teams.get(position);
        holder.teamName.setText(team.getName());
        holder.teamDetails.setText(
                team.getCountry() + " • " + team.getLeague()
                        + " • Est. " + team.getFoundedYear()
                        + " • " + team.getStadium()
        );

        // LAMBDA: click handler
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onItemClick(team);
            }
        });
    }

    @Override
    public int getItemCount() { return teams.size(); }

    static class TeamViewHolder extends RecyclerView.ViewHolder {
        TextView teamName, teamDetails;
        TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            teamName = itemView.findViewById(R.id.teamName);
            teamDetails = itemView.findViewById(R.id.teamDetails);
        }
    }
}
