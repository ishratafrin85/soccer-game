package com.isratafrin.soccer.data;

import com.isratafrin.soccer.model.Player;
import java.util.List;

/**
 * PlayerRepository — extends Repository<Player>
 */
public class PlayerRepository extends Repository<Player> {

    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equalsIgnoreCase(team));
    }

    public List<Player> filterByPosition(String position) {
        return filter(player -> player.getPosition().equalsIgnoreCase(position));
    }
}
