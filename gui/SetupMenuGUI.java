package me.dqrmatico.annihilation.gui;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class SetupMenuGUI {

    public static void open(Player player) {

        // 18 slots (2 filas)
        Inventory inv = Bukkit.createInventory(null, 18,
                ChatColor.GOLD + "Annihilation Setup");

        if (!Annihilation.getInstance().getSetupFileManager().isLobbySet()) {

            // Lana roja en el centro visual
            ItemStack wool = new ItemStack(Material.WOOL, 1, (short) 14);
            ItemMeta meta = wool.getItemMeta();
            meta.setDisplayName(ChatColor.RED + "Set Lobby Spawn");
            wool.setItemMeta(meta);

            inv.setItem(8, wool);

        } else {

            inv.setItem(4, create(Material.BEACON,
                    ChatColor.GREEN + "Configurar Lobby"));

            inv.setItem(8, create(Material.MAP,
                    ChatColor.YELLOW + "Configurar Mapa"));

            inv.setItem(12, create(Material.BOOK,
                    ChatColor.AQUA + "Importar Mapa"));
        }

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
