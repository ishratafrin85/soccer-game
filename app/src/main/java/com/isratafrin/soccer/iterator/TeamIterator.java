package com.isratafrin.soccer.iterator;

import com.isratafrin.soccer.model.Team;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * =====================================================
 * TeamIterator — Walks through teams one by one
 * =====================================================
 *
 * Usage:
 *   TeamIterator it = new TeamIterator(teamList);
 *   while (it.hasNext()) {
 *       Team t = it.next();
 *       Log.d("ITER", t.getName());
 *   }
 */
public class TeamIterator implements CustomIterator<Team> {

    private List<Team> teams;
    private int position;  // Like a bookmark

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
        this.position = 0;
    }

    @Override
    public boolean hasNext() {
        return position < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more teams!");
        }
        Team team = teams.get(position);
        position++;
        return team;
    }
}
