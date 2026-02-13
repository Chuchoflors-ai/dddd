package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.game.CountdownTask;
import me.dqrmatico.annihilation.game.GameState;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    private final Annihilation plugin;

    public JoinListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {

        // Si el jugador está configurando mapa, no darle items lobby
        if (plugin.isSetupPlayer(e.getPlayer().getUniqueId())) {
            return;
        }

        if (plugin.getGameManager().getGameState() == GameState.LOBBY) {

            plugin.getLobbyManager().giveLobbyItems(e.getPlayer());
            plugin.getScoreboardManager().setLobbyBoard(e.getPlayer());

            // Iniciar countdown cuando haya 4 jugadores
            if (!plugin.getGameManager().isCountdownRunning()
                    && Bukkit.getOnlinePlayers().size() >= 4) {

                plugin.getGameManager().setGameState(GameState.COUNTDOWN);
                plugin.getGameManager().setCountdownRunning(true);
                plugin.getGameManager().setCountdownTime(30);

                new CountdownTask(plugin).runTaskTimer(plugin, 0L, 20L);
            }
        }

        else if (plugin.getGameManager().getGameState() == GameState.INGAME) {
            plugin.getScoreboardManager().setGameBoard(e.getPlayer());
        }
    }
}
