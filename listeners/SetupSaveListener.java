package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class SetupSaveListener implements Listener {

    private final Annihilation plugin;

    public SetupSaveListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent e) {

        Player player = e.getPlayer();

        if (!plugin.isSetupPlayer(player.getUniqueId())) return;

        if (e.getMessage().equalsIgnoreCase("/anni guardar")) {

            e.setCancelled(true);

            plugin.removeSetupPlayer(player.getUniqueId());

            player.teleport(plugin.getLobbyManager().getLobbySpawn());

            player.getInventory().clear();

            player.sendMessage(ChatColor.GREEN + "Mapa guardado correctamente.");
        }
    }
}
