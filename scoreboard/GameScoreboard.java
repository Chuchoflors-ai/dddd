package me.dqrmatico.annihilation.scoreboard;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class GameScoreboard {

    private final Annihilation plugin;

    public GameScoreboard(Annihilation plugin) {
        this.plugin = plugin;
    }

    public void setBoard(Player player) {

        FileConfiguration config = plugin.getConfigManager().getScoreboardConfig();

        Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
        Objective obj = board.registerNewObjective("game", "dummy");

        obj.setDisplaySlot(DisplaySlot.SIDEBAR);
        obj.setDisplayName(color(config.getString("game.title")));

        List<String> lines = config.getStringList("game.lines");

        int score = lines.size();

        for (String line : lines) {

            line = line
                    .replace("%date%", getDate())
                    .replace("%phase%", String.valueOf(plugin.getGameManager().getCurrentPhase()))
                    .replace("%phasetime%", formatTime(plugin.getGameManager().getPhaseTime()))
                    .replace("%blue%", String.valueOf(plugin.getGameManager().getNexusHealth("BLUE")))
                    .replace("%red%", String.valueOf(plugin.getGameManager().getNexusHealth("RED")))
                    .replace("%yellow%", String.valueOf(plugin.getGameManager().getNexusHealth("YELLOW")))
                    .replace("%green%", String.valueOf(plugin.getGameManager().getNexusHealth("GREEN")))
                    .replace("%kills%", "0"); // luego lo conectamos al sistema de kills real

            obj.getScore(color(line)).setScore(score);
            score--;
        }

        player.setScoreboard(board);
    }

    private String color(String s) {
        return ChatColor.translateAlternateColorCodes('&', s);
    }

    private String formatTime(int seconds) {
        int m = seconds / 60;
        int s = seconds % 60;
        return String.format("%02d:%02d", m, s);
    }

    private String getDate() {
        return new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
    }
}
