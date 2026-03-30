package com.isratafrin.soccer.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.isratafrin.soccer.R;
import com.isratafrin.soccer.model.Match;

import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {

    private List<Match> matches;
    private TeamAdapter.OnItemClickListener<Match> clickListener;

    public MatchAdapter(List<Match> matches) {
        this.matches = matches;
    }

    public void setOnItemClickListener(TeamAdapter.OnItemClickListener<Match> listener) {
        this.clickListener = listener;
    }

    public void updateData(List<Match> newMatches) {
        this.matches = newMatches;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_match, parent, false);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) {
        Match match = matches.get(position);
        holder.matchTitle.setText(
                match.getHomeTeam() + "  " + match.getScore() + "  " + match.getAwayTeam()
        );
        holder.matchDetails.setText(
                match.getLeague() + " • " + match.getDate() + " • " + match.getVenue()
        );
        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) clickListener.onItemClick(match);
        });
    }

    @Override
    public int getItemCount() { return matches.size(); }

    static class MatchViewHolder extends RecyclerView.ViewHolder {
        TextView matchTitle, matchDetails;
        MatchViewHolder(@NonNull View itemView) {
            super(itemView);
            matchTitle = itemView.findViewById(R.id.matchTitle);
            matchDetails = itemView.findViewById(R.id.matchDetails);
        }
    }
}
