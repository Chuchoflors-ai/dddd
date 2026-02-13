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

public class MapVoteGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 27,
                ChatColor.GOLD + "Votar Mapa");

        File folder = new File(Annihilation.getInstance().getDataFolder(), "maps");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File[] files = folder.listFiles();

        if (files == null || files.length == 0) {

            ItemStack noMaps = new ItemStack(Material.BARRIER);
            ItemMeta meta = noMaps.getItemMeta();
            meta.setDisplayName(ChatColor.RED + "No hay mapas disponibles");
            noMaps.setItemMeta(meta);

            inv.setItem(13, noMaps);

            player.openInventory(inv);
            return;
        }

        int slot = 0;

        for (File file : files) {

            if (!file.getName().endsWith(".yml")) continue;

            String mapName = file.getName().replace(".yml", "");

            ItemStack item = new ItemStack(Material.EMPTY_MAP);
            ItemMeta meta = item.getItemMeta();
            meta.setDisplayName(ChatColor.YELLOW + mapName);
            item.setItemMeta(meta);

            inv.setItem(slot, item);
            slot++;
        }

        player.openInventory(inv);
    }
}
