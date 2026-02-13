package me.dqrmatico.annihilation.game;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.scheduler.BukkitRunnable;

public class CountdownTask extends BukkitRunnable {

    private final Annihilation plugin;

    public CountdownTask(Annihilation plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {

        if (Bukkit.getOnlinePlayers().size() < 4) {

            Bukkit.broadcastMessage(ChatColor.RED + "Jugadores insuficientes. Countdown cancelado.");

            plugin.getGameManager().setCountdownRunning(false);
            plugin.getGameManager().setCountdownTime(30);

            Bukkit.getOnlinePlayers().forEach(p ->
                    plugin.getScoreboardManager().updateBoard(p));

            cancel();
            return;
        }

        int time = plugin.getGameManager().getCountdownTime();

        if (time <= 0) {

            Bukkit.broadcastMessage(ChatColor.GREEN + "La partida ha comenzado!");

            plugin.getGameManager().setGameState(GameState.INGAME);
            plugin.getGameManager().setCountdownRunning(false);

            Bukkit.getOnlinePlayers().forEach(p ->
                    plugin.getScoreboardManager().updateBoard(p));

            cancel();
            return;
        }

        if (time <= 10 || time % 5 == 0) {
            Bukkit.broadcastMessage(ChatColor.YELLOW + "La partida comienza en " + time + " segundos.");
        }

        plugin.getGameManager().setCountdownTime(time - 1);

        Bukkit.getOnlinePlayers().forEach(p ->
                plugin.getScoreboardManager().updateBoard(p));
    }
}
