package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.io.File;
import java.util.Arrays;

public class MapListListener implements Listener {

    private final Annihilation plugin;

    public MapListListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (!e.getView().getTitle().equals(ChatColor.GOLD + "Seleccionar Mapa"))
            return;

        e.setCancelled(true);

        if (e.getCurrentItem() == null) return;
        if (!e.getCurrentItem().hasItemMeta()) return;

        Player player = (Player) e.getWhoClicked();
        String worldName = ChatColor.stripColor(
                e.getCurrentItem().getItemMeta().getDisplayName());

        File worldFolder = new File(
                plugin.getDataFolder() + "/worlds/" + worldName);

        if (!worldFolder.exists()) {
            player.sendMessage(ChatColor.RED + "El mapa no existe.");
            return;
        }

        // Cargar mundo si no está cargado
        World world = Bukkit.getWorld(worldName);

        if (world == null) {
            WorldCreator wc = new WorldCreator(worldName);
            wc.environment(World.Environment.NORMAL);
            world = wc.createWorld();
        }

        // Teletransportar
        player.teleport(world.getSpawnLocation());
        player.sendMessage(ChatColor.GREEN + "Modo configuración activado.");

        // Agregar jugador a modo setup
        plugin.addSetupPlayer(player.getUniqueId());

        // Crear pico especial identificado
        ItemStack pick = new ItemStack(Material.DIAMOND_PICKAXE);
        ItemMeta meta = pick.getItemMeta();

        meta.setDisplayName("§c§lANII CONFIG TOOL");
        meta.setLore(Arrays.asList("§7Herramienta de configuración"));
        pick.setItemMeta(meta);

        // Limpiar inventario y dar pico
        player.getInventory().clear();
        player.getInventory().addItem(pick);

        player.closeInventory();
    }
}
