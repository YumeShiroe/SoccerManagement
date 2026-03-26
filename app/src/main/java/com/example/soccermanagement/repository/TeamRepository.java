package com.example.soccermanagement.repository;

import com.example.soccermanagement.models.Team;
import java.util.List;

public class TeamRepository extends repository<Team> {
    // specilized repo for team
    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }
}
