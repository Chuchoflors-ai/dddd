package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.gui.TeamGUI;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class GUIListener implements Listener {

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {

        if (e.getItem() == null) return;
        if (!e.getItem().hasItemMeta()) return;

        String name = e.getItem().getItemMeta().getDisplayName();
        Player player = e.getPlayer();

        if (name.equals(ChatColor.RED + "Equipos")) {

            e.setCancelled(true);
            TeamGUI.open(player);
        }
    }
}
