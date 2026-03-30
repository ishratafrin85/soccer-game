package com.isratafrin.soccer.model;

/**
 * =====================================================
 * Team — A REAL-WORLD THING (Model Class)
 * =====================================================
 *
 * This represents one soccer team.
 * It "implements SoccerEntity" — meaning it signed
 * the contract and MUST provide getId() and getName().
 *
 * Think of it like a row in a spreadsheet:
 *   | Name          | Country | League   | Stadium    | Year |
 *   | FC Barcelona  | Spain   | La Liga  | Camp Nou   | 1899 |
 */
public class Team implements SoccerEntity {

    private String id;
    private String name;
    private String country;
    private String league;
    private String stadium;
    private int foundedYear;

    // Constructor — how we CREATE a new Team
    public Team(String name, String country, String league,
                String stadium, int foundedYear) {
        this.id = "team_" + name.toLowerCase().replace(" ", "_");
        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.foundedYear = foundedYear;
    }

    // --- SoccerEntity contract (required by the interface) ---
    @Override
    public String getId() { return id; }

    @Override
    public String getName() { return name; }

    // --- Team-specific getters ---
    public String getCountry() { return country; }
    public String getLeague() { return league; }
    public String getStadium() { return stadium; }
    public int getFoundedYear() { return foundedYear; }

    @Override
    public String toString() {
        return name + " (" + country + ", " + league + ")";
    }
}
