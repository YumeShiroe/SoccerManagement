package com.example.soccermanagement.models;

public class Team implements SoccerEntity {
    private String name;
    private String country;
    private String stadium;
    private String league;
    private int foundedYear;

    public Team(String name, String country, String league, String stadium, int foundedYear) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }

        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.foundedYear = foundedYear;
    }

    public String getId() {
        return name;
    }
    public String getName() {
        return name;
    }
    public String getCountry() {
        return country;
    }
    public String getStadium() {
        return stadium;
    }
    public int getFoundedYear() {
        return foundedYear;
    }
    public String getLeague() {
        return league;
    }
}
