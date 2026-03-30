package com.isratafrin.soccer.data;

import com.isratafrin.soccer.model.Team;
import java.util.List;

/**
 * TeamRepository — extends Repository<Team>
 * Inherits ALL methods (add, getAll, filter, sort, searchByName)
 * and adds team-specific filters on top.
 */
public class TeamRepository extends Repository<Team> {

    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }

    public List<Team> filterByCountry(String country) {
        return filter(team -> team.getCountry().equalsIgnoreCase(country));
    }
}
