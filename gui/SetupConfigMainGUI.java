package me.dqrmatico.annihilation.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class SetupConfigMainGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 27,
                ChatColor.DARK_RED + "Configuración del Mapa");

        inv.setItem(11, create(Material.ENDER_STONE,
                ChatColor.RED + "Configurar Nexos"));

        inv.setItem(13, create(Material.BED,
                ChatColor.AQUA + "Configurar Spawns"));

        inv.setItem(15, create(Material.DIAMOND_ORE,
                ChatColor.GOLD + "Configurar Recursos"));

        player.openInventory(inv);
    }

    private static ItemStack create(Material mat, String name) {

        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        item.setItemMeta(meta);

        return item;
    }
}
