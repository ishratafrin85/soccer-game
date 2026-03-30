package com.isratafrin.soccer.model;

/**
 * =====================================================
 * Player — Represents one soccer player
 * =====================================================
 *
 * Same pattern as Team — implements SoccerEntity.
 */
public class Player implements SoccerEntity {

    private String id;
    private String name;
    private int age;
    private String country;
    private String position;   // Forward, Midfielder, Defender, Goalkeeper
    private String team;       // Which team they play for
    private int jerseyNumber;

    public Player(String name, int age, String country,
                  String position, String team, int jerseyNumber) {
        this.id = "player_" + name.toLowerCase().replace(" ", "_");
        this.name = name;
        this.age = age;
        this.country = country;
        this.position = position;
        this.team = team;
        this.jerseyNumber = jerseyNumber;
    }

    @Override
    public String getId() { return id; }

    @Override
    public String getName() { return name; }

    public int getAge() { return age; }
    public String getCountry() { return country; }
    public String getPosition() { return position; }
    public String getTeam() { return team; }
    public int getJerseyNumber() { return jerseyNumber; }

    @Override
    public String toString() {
        return name + " (#" + jerseyNumber + ", " + position + ", " + team + ")";
    }
}
