package com.isratafrin.soccer.ui;

import android.os.Bundle;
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
import com.isratafrin.soccer.data.MatchRepository;
import com.isratafrin.soccer.model.Match;
import com.isratafrin.soccer.ui.adapter.MatchAdapter;

public class MatchFragment extends Fragment {

    private MatchRepository matchRepo;
    private MatchAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        matchRepo = new MatchRepository();
        matchRepo.addAll(DataProvider.createSampleMatches());

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new MatchAdapter(matchRepo.getAll());

        // LAMBDA: click handler
        adapter.setOnItemClickListener(match -> {
            Toast.makeText(getContext(),
                    match.getHomeTeam() + " " + match.getScore()
                            + " " + match.getAwayTeam(),
                    Toast.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);
        return view;
    }

    public void search(String query) {
        if (adapter == null) return;
        if (query.isEmpty()) {
            adapter.updateData(matchRepo.getAll());
        } else {
            adapter.updateData(matchRepo.searchByName(query));
        }
    }

    public void sortAZ() {
        if (adapter == null) return;
        adapter.updateData(matchRepo.sort(
                (a, b) -> a.getName().compareTo(b.getName())
        ));
    }

    public void sortZA() {
        if (adapter == null) return;
        adapter.updateData(matchRepo.sort(
                (a, b) -> b.getName().compareTo(a.getName())
        ));
    }
}
