package me.dqrmatico.annihilation.scoreboard;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LobbyScoreboard {

    private final Annihilation plugin;

    public LobbyScoreboard(Annihilation plugin) {
        this.plugin = plugin;
    }

    public void setBoard(Player player) {

        FileConfiguration config = plugin.getConfigManager().getScoreboardConfig();

        Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
        Objective obj = board.registerNewObjective("lobby", "dummy");

        obj.setDisplaySlot(DisplaySlot.SIDEBAR);
        obj.setDisplayName(color(config.getString("lobby.title")));

        List<String> lines = config.getStringList("lobby.lines");

        int score = lines.size();

        Set<String> used = new HashSet<>();

        for (String line : lines) {

            line = line
                    .replace("%date%", getDate())
                    .replace("%players%", String.valueOf(Bukkit.getOnlinePlayers().size()))
                    .replace("%countdown%", plugin.getGameManager().isCountdownRunning()
                            ? String.valueOf(plugin.getGameManager().getCountdownTime())
                            : "Esperando...");

            String colored = color(line);

            // 🔥 FIX DUPLICADOS (Spigot 1.8 bug)
            while (used.contains(colored)) {
                colored = colored + ChatColor.RESET;
            }

            used.add(colored);

            obj.getScore(colored).setScore(score);
            score--;
        }

        player.setScoreboard(board);
    }

    private String color(String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }

    private String getDate() {
        return new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
    }
}
