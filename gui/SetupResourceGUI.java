package me.dqrmatico.annihilation.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class SetupResourceGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 27,
                ChatColor.GOLD + "Seleccionar Recurso");

        inv.setItem(9, create(Material.IRON_ORE, ChatColor.GRAY + "Hierro"));
        inv.setItem(11, create(Material.GOLD_ORE, ChatColor.GOLD + "Oro"));
        inv.setItem(13, create(Material.EMERALD_ORE, ChatColor.GREEN + "Esmeralda"));
        inv.setItem(15, create(Material.COAL_ORE, ChatColor.DARK_GRAY + "Carbón"));
        inv.setItem(17, create(Material.LOG, ChatColor.YELLOW + "Madera"));
        inv.setItem(22, create(Material.MELON_BLOCK, ChatColor.GREEN + "Sandías"));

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
