package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.gui.MapVoteGUI;
import me.dqrmatico.annihilation.gui.KitGUI; // 🔥 AGREGADO
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class LobbyItemListener implements Listener {

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {

        if (e.getItem() == null) return;

        ItemStack item = e.getItem();

        if (!item.hasItemMeta()) return;
        if (!item.getItemMeta().hasDisplayName()) return;

        String name = item.getItemMeta().getDisplayName();

        // =========================
        // 🔥 KITS (ESMERALDA)
        // =========================

        if (name.equals(ChatColor.LIGHT_PURPLE + "Kits")) {

            e.setCancelled(true);

            KitGUI.open(e.getPlayer());
            return;
        }

        // =========================
        // MAPAS
        // =========================

        if (name.equals(ChatColor.YELLOW + "Votación de Mapas")) {

            e.setCancelled(true);

            MapVoteGUI.open(e.getPlayer());
        }
    }
}
