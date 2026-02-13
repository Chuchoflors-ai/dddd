package me.dqrmatico.annihilation.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class KitGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 27, ChatColor.LIGHT_PURPLE + "Seleccionar Kit");

        inv.setItem(11, create(Material.IRON_SWORD, "&cWarrior"));
        inv.setItem(13, create(Material.BOW, "&aArcher"));
        inv.setItem(15, create(Material.IRON_PICKAXE, "&eMiner"));

        player.openInventory(inv);
    }

    private static ItemStack create(Material mat, String name) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));
        item.setItemMeta(meta);
        return item;
    }
}
