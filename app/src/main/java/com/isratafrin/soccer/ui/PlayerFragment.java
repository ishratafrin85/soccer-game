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
import com.isratafrin.soccer.data.PlayerRepository;
import com.isratafrin.soccer.model.Player;
import com.isratafrin.soccer.ui.adapter.PlayerAdapter;

public class PlayerFragment extends Fragment {

    private PlayerRepository playerRepo;
    private PlayerAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);

        playerRepo = new PlayerRepository();
        playerRepo.addAll(DataProvider.createSamplePlayers());

        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new PlayerAdapter(playerRepo.getAll());

        // LAMBDA: click handler
        adapter.setOnItemClickListener(player -> {
            Toast.makeText(getContext(),
                    player.getName() + " plays for " + player.getTeam(),
                    Toast.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);
        return view;
    }

    public void search(String query) {
        if (adapter == null) return;
        if (query.isEmpty()) {
            adapter.updateData(playerRepo.getAll());
        } else {
            adapter.updateData(playerRepo.searchByName(query));
        }
    }

    public void sortAZ() {
        if (adapter == null) return;
        adapter.updateData(playerRepo.sort(
                (a, b) -> a.getName().compareTo(b.getName())
        ));
    }

    public void sortZA() {
        if (adapter == null) return;
        adapter.updateData(playerRepo.sort(
                (a, b) -> b.getName().compareTo(a.getName())
        ));
    }
}
