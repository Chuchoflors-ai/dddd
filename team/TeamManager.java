package me.dqrmatico.annihilation.team;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TeamManager {

    private final Map<UUID, GameTeam> playerTeams = new HashMap<>();

    public void setTeam(Player player, GameTeam team) {
        playerTeams.put(player.getUniqueId(), team);
        updatePlayerName(player, team);
    }

    public GameTeam getTeam(Player player) {
        return playerTeams.get(player.getUniqueId());
    }

    // 🔥 NUEVO - obtener equipo por UUID
    public GameTeam getTeam(UUID uuid) {
        return playerTeams.get(uuid);
    }

    // 🔥 NUEVO - obtener equipo como nombre (para KitManager)
    public String getPlayerTeam(UUID uuid) {

        GameTeam team = playerTeams.get(uuid);

        if (team == null) return null;

        return team.name(); // RED, BLUE, etc
    }

    public int getTeamSize(GameTeam team) {
        int count = 0;
        for (GameTeam t : playerTeams.values()) {
            if (t == team) count++;
        }
        return count;
    }

    private void updatePlayerName(Player player, GameTeam team) {
        player.setDisplayName(team.getColor() + player.getName());
        player.setPlayerListName(team.getColor() + player.getName());
    }
}
