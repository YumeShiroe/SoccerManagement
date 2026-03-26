package com.example.soccermanagement.models;

public class Player implements SoccerEntity {
    private String name;
    private String nationality;
    private String position;
    private String team;
    private int age;
    private int jerseyNumber;

    public Player(String name, int age, String nationality, String position, String team, int jerseyNumber) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = name;
        this.nationality = nationality;
        this.team = team;
        this.position = position;
        this.age = age;
        this.jerseyNumber = jerseyNumber;
    }

    public String getId() {
        return name + "_" + jerseyNumber;
    }
    public String getName() {
        return name;
    }
    public String getNationality() {
        return nationality;
    }
    public String getTeam() {
        return team;
    }
    public String getPosition() {
        return position;
    }
    public int getAge() {
        return age;
    }
    public int jerseyNumber() {
        return jerseyNumber;
    }
}
