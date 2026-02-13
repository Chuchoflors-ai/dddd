package me.dqrmatico.annihilation.gui;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

import java.io.File;

public class MapListGUI {

    public static void open(Player player) {

        File worldsFolder = new File(
                Annihilation.getInstance().getDataFolder(), "worlds");

        if (!worldsFolder.exists()) {
            worldsFolder.mkdirs();
        }

        File[] maps = worldsFolder.listFiles(File::isDirectory);

        int size = 27;
        Inventory inv = Bukkit.createInventory(null, size,
                ChatColor.GOLD + "Seleccionar Mapa");

        if (maps != null) {

            for (File map : maps) {

                ItemStack item = new ItemStack(Material.GRASS);
                ItemMeta meta = item.getItemMeta();

                meta.setDisplayName(ChatColor.GREEN + map.getName());
                item.setItemMeta(meta);

                inv.addItem(item);
            }
        }

        player.openInventory(inv);
    }
}
