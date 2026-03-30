package com.isratafrin.soccer.ui;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.isratafrin.soccer.R;
import com.isratafrin.soccer.data.DataProvider;
import com.isratafrin.soccer.data.TeamRepository;
import com.isratafrin.soccer.iterator.TeamIterator;
import com.isratafrin.soccer.model.Team;
import com.isratafrin.soccer.ui.adapter.TeamAdapter;

import java.util.List;

/**
 * =====================================================
 * TeamFragment — THE TEAMS TAB
 * =====================================================
 *
 * Demonstrates: Repository, Iterator, Lambda
 */
public class TeamFragment extends Fragment {

    private TeamRepository teamRepo;
    private TeamAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        // Step 1: Load data into the generic repository
        teamRepo = new TeamRepository();
        teamRepo.addAll(DataProvider.createSampleTeams());

        // Step 2: DEMONSTRATE THE ITERATOR
        TeamIterator iterator = new TeamIterator(teamRepo.getAll());
        while (iterator.hasNext()) {
            Team team = iterator.next();
            Log.d("TeamIterator", "Visited: " + team.getName());
        }

        // Step 3: Set up the list UI
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new TeamAdapter(teamRepo.getAll());

        // LAMBDA: click handler
        adapter.setOnItemClickListener(team -> {
            Toast.makeText(getContext(),
                    team.getName() + " — " + team.getStadium(),
                    Toast.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);
        return view;
    }

    public void search(String query) {
        if (adapter == null) return;
        if (query.isEmpty()) {
            adapter.updateData(teamRepo.getAll());
        } else {
            adapter.updateData(teamRepo.searchByName(query));
        }
    }

    // LAMBDA: sort comparator A→Z
    public void sortAZ() {
        if (adapter == null) return;
        adapter.updateData(teamRepo.sort(
                (a, b) -> a.getName().compareTo(b.getName())
        ));
    }

    // LAMBDA: sort comparator Z→A
    public void sortZA() {
        if (adapter == null) return;
        adapter.updateData(teamRepo.sort(
                (a, b) -> b.getName().compareTo(a.getName())
        ));
    }
}
