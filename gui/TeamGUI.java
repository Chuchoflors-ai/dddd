package me.dqrmatico.annihilation.gui;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.team.GameTeam;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;

public class TeamGUI {

    public static void open(Player player) {

        Inventory inv = Bukkit.createInventory(null, 27,
                ChatColor.GOLD + "Selecciona tu equipo");

        for (GameTeam team : GameTeam.values()) {

            ItemStack wool = new ItemStack(Material.WOOL, 1,
                    getData(team));

            ItemMeta meta = wool.getItemMeta();
            int size = Annihilation.getInstance()
                    .getTeamManager()
                    .getTeamSize(team);

            meta.setDisplayName(team.getColor() + team.getName()
                    + ChatColor.GRAY + " (" + size + ")");
            wool.setItemMeta(meta);

            inv.addItem(wool);
        }

        player.openInventory(inv);
    }

    private static short getData(GameTeam team) {
        switch (team) {
            case RED: return 14;
            case BLUE: return 11;
            case GREEN: return 5;
            case YELLOW: return 4;
        }
        return 0;
    }
}
