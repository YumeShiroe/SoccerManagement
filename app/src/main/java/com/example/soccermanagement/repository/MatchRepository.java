package com.example.soccermanagement.repository;

import com.example.soccermanagement.models.Match;
import java.util.List;
public class MatchRepository extends repository<Match> {
    // specialized repo for match
    public List<Match> filterByTeam(String teamName) {
        return filter(match -> match.getHomeTeam().equalsIgnoreCase(teamName) || match.getAwayTeam().equalsIgnoreCase(teamName));
    }
}
