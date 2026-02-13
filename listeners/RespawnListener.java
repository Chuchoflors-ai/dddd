package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.game.GameState;
import me.dqrmatico.annihilation.team.GameTeam;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.entity.Player;

public class RespawnListener implements Listener {

    private final Annihilation plugin;

    public RespawnListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent e) {

        Player player = e.getPlayer();

        // 🔥 Solo si está en partida
        if (!plugin.getGameManager().isInGame())
            return;

        GameTeam team = plugin.getTeamManager().getTeam(player);

        if (team == null) {
            player.sendMessage("§cError: No tienes equipo asignado.");
            return;
        }

        // 🔥 Si el nexo está destruido → eliminado
        if (!plugin.getGameManager().isNexusAlive(team.name())) {

            player.sendMessage("§cTu nexo fue destruido. Estás eliminado.");

            player.setGameMode(GameMode.SPECTATOR);
            return;
        }

        String map = plugin.getGameManager().getCurrentMap();

        if (map == null) {
            player.sendMessage("§cError: No hay mapa activo.");
            return;
        }

        // 🔥 Obtener spawn aleatorio del equipo
        Location spawn = plugin.getMapSetupManager()
                .getRandomTeamSpawn(map, team.name());

        if (spawn == null) {

            player.sendMessage("§cError: No hay spawn configurado para tu equipo.");
            return;
        }

        // 🔥 FORZAR respawn location
        e.setRespawnLocation(spawn);
    }
}
