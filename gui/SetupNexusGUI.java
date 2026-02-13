package me.dqrmatico.annihilation.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class SetupNexusGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 27,
                ChatColor.RED + "Seleccionar Nexus");

        inv.setItem(10, wool((short)14, ChatColor.RED + "Nexus Rojo"));
        inv.setItem(12, wool((short)11, ChatColor.BLUE + "Nexus Azul"));
        inv.setItem(14, wool((short)13, ChatColor.GREEN + "Nexus Verde"));
        inv.setItem(16, wool((short)4, ChatColor.YELLOW + "Nexus Amarillo"));

        player.openInventory(inv);
    }

    private static ItemStack wool(short data, String name) {

        ItemStack item = new ItemStack(Material.WOOL, 1, data);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        item.setItemMeta(meta);

        return item;
    }
}
