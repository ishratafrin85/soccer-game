package com.isratafrin.soccer.model;

/**
 * =====================================================
 * Match — Represents one soccer match
 * =====================================================
 */
public class Match implements SoccerEntity {

    private String id;
    private String homeTeam;
    private String awayTeam;
    private String score;
    private String league;
    private String date;
    private String venue;

    public Match(String homeTeam, String awayTeam, String score,
                 String league, String date, String venue) {
        this.id = "match_" + homeTeam.toLowerCase().replace(" ", "_")
                + "_vs_" + awayTeam.toLowerCase().replace(" ", "_");
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
        this.league = league;
        this.date = date;
        this.venue = venue;
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() { return homeTeam; }
    public String getAwayTeam() { return awayTeam; }
    public String getScore() { return score; }
    public String getLeague() { return league; }
    public String getDate() { return date; }
    public String getVenue() { return venue; }

    @Override
    public String toString() {
        return homeTeam + " " + score + " " + awayTeam + " (" + league + ")";
    }
}
