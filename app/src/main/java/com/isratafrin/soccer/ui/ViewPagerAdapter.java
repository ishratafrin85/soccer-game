package com.isratafrin.soccer.ui;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/**
 * ViewPagerAdapter — tells ViewPager2 which fragment
 * to show for each tab:
 *   Tab 0 → Teams
 *   Tab 1 → Players
 *   Tab 2 → Matches
 */
public class ViewPagerAdapter extends FragmentStateAdapter {

    private final TeamFragment teamFragment = new TeamFragment();
    private final PlayerFragment playerFragment = new PlayerFragment();
    private final MatchFragment matchFragment = new MatchFragment();

    public ViewPagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:  return teamFragment;
            case 1:  return playerFragment;
            case 2:  return matchFragment;
            default: return teamFragment;
        }
    }

    @Override
    public int getItemCount() { return 3; }

    // Getters so MainActivity can talk to each fragment
    public TeamFragment getTeamFragment()     { return teamFragment; }
    public PlayerFragment getPlayerFragment() { return playerFragment; }
    public MatchFragment getMatchFragment()   { return matchFragment; }
}
