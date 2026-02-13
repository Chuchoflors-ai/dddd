package me.dqrmatico.annihilation.files;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class SetupFileManager {

    private final Annihilation plugin;
    private File file;
    private FileConfiguration config;

    public SetupFileManager(Annihilation plugin) {

        this.plugin = plugin;

        file = new File(plugin.getDataFolder(), "setup.yml");

        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        config = YamlConfiguration.loadConfiguration(file);
    }

    public boolean isLobbySet() {
        return config.contains("lobby.world");
    }

    public void setLobby(org.bukkit.Location loc) {

        config.set("lobby.world", loc.getWorld().getName());
        config.set("lobby.x", loc.getX());
        config.set("lobby.y", loc.getY());
        config.set("lobby.z", loc.getZ());
        config.set("lobby.yaw", loc.getYaw());
        config.set("lobby.pitch", loc.getPitch());

        save();
    }

    public void save() {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
