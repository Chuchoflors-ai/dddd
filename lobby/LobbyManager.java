package me.dqrmatico.annihilation.lobby;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class LobbyManager {

    private Location lobbySpawn;

    // =========================
    // ITEMS LOBBY
    // =========================

    public void giveLobbyItems(Player player) {

        player.getInventory().clear();

        // Equipos
        ItemStack equipos = new ItemStack(Material.WOOL, 1, (short) 14);
        ItemMeta equiposMeta = equipos.getItemMeta();
        equiposMeta.setDisplayName(ChatColor.RED + "Equipos");
        equipos.setItemMeta(equiposMeta);

        // 🔥 Kits (ahora es ESMERALDA)
        ItemStack kits = new ItemStack(Material.EMERALD);
        ItemMeta kitsMeta = kits.getItemMeta();
        kitsMeta.setDisplayName(ChatColor.LIGHT_PURPLE + "Kits");
        kits.setItemMeta(kitsMeta);

        // Mapas
        ItemStack mapas = new ItemStack(Material.EMPTY_MAP);
        ItemMeta mapasMeta = mapas.getItemMeta();
        mapasMeta.setDisplayName(ChatColor.YELLOW + "Votación de Mapas");
        mapas.setItemMeta(mapasMeta);

        player.getInventory().setItem(2, equipos);
        player.getInventory().setItem(4, kits);
        player.getInventory().setItem(6, mapas);
    }

    // =========================
    // SISTEMA SPAWN LOBBY
    // =========================

    public void setLobbySpawn(Location loc) {

        this.lobbySpawn = loc;

        Annihilation plugin = Annihilation.getInstance();

        plugin.getConfig().set("lobby.world", loc.getWorld().getName());
        plugin.getConfig().set("lobby.x", loc.getX());
        plugin.getConfig().set("lobby.y", loc.getY());
        plugin.getConfig().set("lobby.z", loc.getZ());
        plugin.getConfig().set("lobby.yaw", loc.getYaw());
        plugin.getConfig().set("lobby.pitch", loc.getPitch());

        plugin.saveConfig();
    }

    public Location getLobbySpawn() {

        if (lobbySpawn != null) {
            return lobbySpawn;
        }

        Annihilation plugin = Annihilation.getInstance();

        if (!plugin.getConfig().contains("lobby.world")) {
            return Bukkit.getWorlds().get(0).getSpawnLocation();
        }

        String worldName = plugin.getConfig().getString("lobby.world");
        World world = Bukkit.getWorld(worldName);

        if (world == null) {
            return Bukkit.getWorlds().get(0).getSpawnLocation();
        }

        double x = plugin.getConfig().getDouble("lobby.x");
        double y = plugin.getConfig().getDouble("lobby.y");
        double z = plugin.getConfig().getDouble("lobby.z");
        float yaw = (float) plugin.getConfig().getDouble("lobby.yaw");
        float pitch = (float) plugin.getConfig().getDouble("lobby.pitch");

        lobbySpawn = new Location(world, x, y, z, yaw, pitch);
        return lobbySpawn;
    }
}
