package me.dqrmatico.annihilation.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class SetupSpawnGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 27,
                ChatColor.AQUA + "Seleccionar Spawn");

        inv.setItem(10, create(Material.BED, ChatColor.RED + "Spawn Rojo"));
        inv.setItem(12, create(Material.BED, ChatColor.BLUE + "Spawn Azul"));
        inv.setItem(14, create(Material.BED, ChatColor.GREEN + "Spawn Verde"));
        inv.setItem(16, create(Material.BED, ChatColor.YELLOW + "Spawn Amarillo"));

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
