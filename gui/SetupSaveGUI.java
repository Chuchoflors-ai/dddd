package me.dqrmatico.annihilation.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class SetupSaveGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 9,
                ChatColor.RED + "Configuración del Mapa");

        // Guardar mapa
        ItemStack save = new ItemStack(Material.EMERALD_BLOCK);
        ItemMeta saveMeta = save.getItemMeta();
        saveMeta.setDisplayName(ChatColor.GREEN + "Guardar Mapa");
        save.setItemMeta(saveMeta);

        // Salir configuración
        ItemStack exit = new ItemStack(Material.BARRIER);
        ItemMeta exitMeta = exit.getItemMeta();
        exitMeta.setDisplayName(ChatColor.RED + "Salir Configuración");
        exit.setItemMeta(exitMeta);

        inv.setItem(3, save);
        inv.setItem(5, exit);

        player.openInventory(inv);
    }
}
