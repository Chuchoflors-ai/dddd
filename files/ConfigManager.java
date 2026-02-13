package me.dqrmatico.annihilation.files;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;

public class ConfigManager {

    private final Annihilation plugin;
    private File scoreboardFile;
    private FileConfiguration scoreboardConfig;

    public ConfigManager(Annihilation plugin) {
        this.plugin = plugin;
        createScoreboard();
    }

    private void createScoreboard() {

        scoreboardFile = new File(plugin.getDataFolder(), "scoreboard.yml");

        if (!scoreboardFile.exists()) {
            plugin.saveResource("scoreboard.yml", false);
        }

        scoreboardConfig = YamlConfiguration.loadConfiguration(scoreboardFile);
    }

    public FileConfiguration getScoreboardConfig() {
        return scoreboardConfig;
    }
}
