package me.dqrmatico.annihilation.game;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

public class PhaseTask extends BukkitRunnable {

    private final Annihilation plugin;

    public PhaseTask(Annihilation plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run() {

        if (plugin.getGameManager().getGameState() != GameState.INGAME) {
            cancel();
            return;
        }

        int time = plugin.getGameManager().getPhaseTime();

        if (time <= 0) {
            plugin.getGameManager().nextPhase();
        } else {
            plugin.getGameManager().setPhaseTime(time - 1);
        }

        Bukkit.getOnlinePlayers().forEach(p ->
                plugin.getScoreboardManager().updateBoard(p));
    }
}
