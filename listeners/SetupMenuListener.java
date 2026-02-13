package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.gui.MapListGUI;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.io.File;

public class SetupMenuListener implements Listener {

    private final Annihilation plugin;

    public SetupMenuListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (!e.getView().getTitle().equals(ChatColor.GOLD + "Annihilation Setup"))
            return;

        e.setCancelled(true);

        if (e.getCurrentItem() == null) return;
        if (!e.getCurrentItem().hasItemMeta()) return;

        Player player = (Player) e.getWhoClicked();
        String name = e.getCurrentItem().getItemMeta().getDisplayName();

        if (name.contains("Set Lobby Spawn")) {

            plugin.getSetupFileManager().setLobby(player.getLocation());
            player.sendMessage(ChatColor.GREEN + "Has seteado el spawn del lobby.");
            player.closeInventory();
        }

        if (name.contains("Importar Mapa")) {

            File worldsFolder = new File(plugin.getDataFolder(), "worlds");

            if (!worldsFolder.exists()) {
                worldsFolder.mkdirs();
            }

            player.sendMessage(ChatColor.GREEN + "Carpeta 'worlds' creada. Sube tus mapas ahí.");
        }

        if (name.contains("Configurar Mapa")) {

            MapListGUI.open(player);
        }
    }
}
