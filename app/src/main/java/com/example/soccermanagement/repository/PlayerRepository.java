package com.example.soccermanagement.repository;

import com.example.soccermanagement.models.Player;
import java.util.List;
public class PlayerRepository extends repository<Player> {
    // specialize repo for player
    public List<Player> filterByTeam(String teamName) {
        return filter(player -> player.getTeam().equalsIgnoreCase(teamName));
    }
}
