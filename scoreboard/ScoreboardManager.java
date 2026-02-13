package me.dqrmatico.annihilation.scoreboard;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.game.GameState;
import org.bukkit.entity.Player;

public class ScoreboardManager {

    private final Annihilation plugin;
    private final LobbyScoreboard lobbyScoreboard;
    private final GameScoreboard gameScoreboard;

    public ScoreboardManager(Annihilation plugin) {
        this.plugin = plugin;
        this.lobbyScoreboard = new LobbyScoreboard(plugin);
        this.gameScoreboard = new GameScoreboard(plugin);
    }

    public void updateBoard(Player player) {

        GameState state = plugin.getGameManager().getGameState();

        if (state == GameState.INGAME) {
            gameScoreboard.setBoard(player);
        } else {
            lobbyScoreboard.setBoard(player);
        }
    }

    public void setLobbyBoard(Player player) {
        lobbyScoreboard.setBoard(player);
    }

    public void setGameBoard(Player player) {
        gameScoreboard.setBoard(player);
    }
}
