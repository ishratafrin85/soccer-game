package com.isratafrin.soccer;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.isratafrin.soccer.ui.ViewPagerAdapter;

/**
 * =====================================================
 * MainActivity — THE CONDUCTOR
 * =====================================================
 *
 * Wires together:
 * 1. Tab bar (Teams | Players | Matches)
 * 2. Search bar (filters using lambdas)
 * 3. Sort buttons (sorts using lambdas)
 *
 * All OOP concepts come together here:
 * - Generics:   each fragment uses Repository<T>
 * - Iterator:   TeamFragment demos the TeamIterator
 * - Lambdas:    search, sort, click handlers, tab setup
 * - Interface:  all entities implement SoccerEntity
 */
public class MainActivity extends AppCompatActivity {

    private ViewPagerAdapter pagerAdapter;
    private final String[] tabTitles = {"Teams", "Players", "Matches"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // --- Set up Tabs + ViewPager ---
        ViewPager2 viewPager = findViewById(R.id.viewPager);
        TabLayout tabLayout = findViewById(R.id.tabLayout);

        pagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        // LAMBDA: sets the tab title text
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(tabTitles[position])
        ).attach();

        // --- Set up Search Bar ---
        EditText searchBar = findViewById(R.id.searchBar);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString().trim();
                int currentTab = viewPager.getCurrentItem();

                // Tell the active tab's fragment to filter
                switch (currentTab) {
                    case 0: pagerAdapter.getTeamFragment().search(query);   break;
                    case 1: pagerAdapter.getPlayerFragment().search(query); break;
                    case 2: pagerAdapter.getMatchFragment().search(query);  break;
                }
            }
        });

        // --- Set up Sort Buttons ---
        Button btnSortAZ = findViewById(R.id.btnSortName);
        Button btnSortZA = findViewById(R.id.btnSortReverse);

        // LAMBDA: Sort A→Z
        btnSortAZ.setOnClickListener(v -> {
            int tab = viewPager.getCurrentItem();
            switch (tab) {
                case 0: pagerAdapter.getTeamFragment().sortAZ();   break;
                case 1: pagerAdapter.getPlayerFragment().sortAZ(); break;
                case 2: pagerAdapter.getMatchFragment().sortAZ();  break;
            }
        });

        // LAMBDA: Sort Z→A
        btnSortZA.setOnClickListener(v -> {
            int tab = viewPager.getCurrentItem();
            switch (tab) {
                case 0: pagerAdapter.getTeamFragment().sortZA();   break;
                case 1: pagerAdapter.getPlayerFragment().sortZA(); break;
                case 2: pagerAdapter.getMatchFragment().sortZA();  break;
            }
        });
    }
}
