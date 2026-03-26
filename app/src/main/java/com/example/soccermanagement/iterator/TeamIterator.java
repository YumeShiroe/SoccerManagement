package com.example.soccermanagement.iterator;

import com.example.soccermanagement.models.Team;
import java.util.List;

public class TeamIterator implements CustomIterator<Team> {
    private List<Team> teams;
    private int index;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
        this.index = 0;
    }

    public boolean hasNext() {
        return index < teams.size();
    }
    public Team next() {
        return teams.get(index++);
    }
}
