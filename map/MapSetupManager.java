package me.dqrmatico.annihilation.map;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MapSetupManager {

    private final Annihilation plugin;

    public MapSetupManager(Annihilation plugin) {
        this.plugin = plugin;
    }

    private File getFile(String map) {
        return new File(plugin.getDataFolder() + "/maps/", map + ".yml");
    }

    private FileConfiguration getConfig(String map) {
        return YamlConfiguration.loadConfiguration(getFile(map));
    }

    private void saveConfig(FileConfiguration config, File file) {
        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // ===== GUARDAR NEXUS (MÉTODO ANTIGUO SE MANTIENE)
    // =====================================================

    public void saveLocation(String map, String path, Location loc) {

        File file = getFile(map);
        FileConfiguration config = getConfig(map);

        config.set(path, loc);
        saveConfig(config, file);
    }

    // =====================================================
    // 🔥 NUEVO — GUARDAR NEXUS SEGURO 1.8
    // =====================================================

    public void saveNexus(String map, String team, Location loc) {

        File file = getFile(map);
        FileConfiguration config = getConfig(map);

        String path = "nexus." + team;

        config.set(path + ".world", loc.getWorld().getName());
        config.set(path + ".x", loc.getX());
        config.set(path + ".y", loc.getY());
        config.set(path + ".z", loc.getZ());
        config.set(path + ".yaw", loc.getYaw());
        config.set(path + ".pitch", loc.getPitch());

        saveConfig(config, file);
    }

    // =====================================================
    // ===== SPAWNS MULTIPLES =====
    // =====================================================

    public void addSpawn(String map, String team, Location loc) {

        File file = getFile(map);
        FileConfiguration config = getConfig(map);

        String path = "spawns." + team;

        List<Location> list = (List<Location>) config.get(path);

        if (list == null) {
            list = new ArrayList<>();
        }

        list.add(loc);

        config.set(path, list);
        saveConfig(config, file);
    }

    public List<Location> getTeamSpawns(String map, String team) {

        FileConfiguration config = getConfig(map);
        String path = "spawns." + team;

        List<Location> list = (List<Location>) config.get(path);

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }

    public Location getRandomTeamSpawn(String map, String team) {

        List<Location> spawns = getTeamSpawns(map, team);

        if (spawns.isEmpty()) {
            return Bukkit.getWorlds().get(0).getSpawnLocation();
        }

        return spawns.get(new Random().nextInt(spawns.size()));
    }

    // =====================================================
    // ===== GENERADORES MULTIPLES =====
    // =====================================================

    public void addGenerator(String map, String type, Location loc) {

        File file = getFile(map);
        FileConfiguration config = getConfig(map);

        String path = "generators." + type;

        List<Location> list = (List<Location>) config.get(path);

        if (list == null) {
            list = new ArrayList<>();
        }

        list.add(loc);

        config.set(path, list);
        saveConfig(config, file);
    }

    public List<Location> getGenerators(String map, String type) {

        FileConfiguration config = getConfig(map);
        String path = "generators." + type;

        List<Location> list = (List<Location>) config.get(path);

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }

    // =====================================================
    // ===== OBTENER NEXUS (CORREGIDO SEGURO 1.8)
    // =====================================================

    public Location getNexus(String map, String team) {

        FileConfiguration config = getConfig(map);
        String path = "nexus." + team;

        if (!config.contains(path + ".world")) {
            return null;
        }

        String worldName = config.getString(path + ".world");
        World world = Bukkit.getWorld(worldName);

        if (world == null) return null;

        double x = config.getDouble(path + ".x");
        double y = config.getDouble(path + ".y");
        double z = config.getDouble(path + ".z");
        float yaw = (float) config.getDouble(path + ".yaw");
        float pitch = (float) config.getDouble(path + ".pitch");

        return new Location(world, x, y, z, yaw, pitch);
    }
}
