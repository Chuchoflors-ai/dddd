package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.gui.*;
import me.dqrmatico.annihilation.map.SetupType;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class SetupConfigListener implements Listener {

    private final Annihilation plugin;

    public SetupConfigListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (!(e.getWhoClicked() instanceof Player)) return;

        Player player = (Player) e.getWhoClicked();
        String title = e.getView().getTitle();

        if (e.getCurrentItem() == null) return;
        if (!e.getCurrentItem().hasItemMeta()) return;
        if (!e.getCurrentItem().getItemMeta().hasDisplayName()) return;

        String name = e.getCurrentItem().getItemMeta().getDisplayName();

        // ======================
        // MENU PRINCIPAL
        // ======================

        if (title.equals(ChatColor.DARK_RED + "Configuración del Mapa")) {

            e.setCancelled(true);

            if (name.contains("Nexos")) {
                SetupNexusGUI.open(player);
                return;
            }

            if (name.contains("Spawns")) {
                SetupSpawnGUI.open(player);
                return;
            }

            if (name.contains("Recursos")) {
                SetupResourceGUI.open(player);
                return;
            }
        }

        // ======================
        // MENU NEXUS
        // ======================

        if (title.equals(ChatColor.RED + "Seleccionar Nexus")) {

            e.setCancelled(true);

            if (name.contains("Rojo")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.NEXUS_RED);
            }

            if (name.contains("Azul")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.NEXUS_BLUE);
            }

            if (name.contains("Verde")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.NEXUS_GREEN);
            }

            if (name.contains("Amarillo")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.NEXUS_YELLOW);
            }

            player.sendMessage(ChatColor.YELLOW + "Rompe el bloque del Nexus para guardarlo.");
            player.closeInventory();
        }

        // ======================
        // MENU SPAWN
        // ======================

        if (title.equals(ChatColor.AQUA + "Seleccionar Spawn")) {

            e.setCancelled(true);

            if (name.contains("Rojo")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.SPAWN_RED);
            }

            if (name.contains("Azul")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.SPAWN_BLUE);
            }

            if (name.contains("Verde")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.SPAWN_GREEN);
            }

            if (name.contains("Amarillo")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.SPAWN_YELLOW);
            }

            player.sendMessage(ChatColor.YELLOW + "Rompe el bloque del Spawn para guardarlo.");
            player.closeInventory();
        }

        // ======================
        // MENU RECURSOS
        // ======================

        if (title.equals(ChatColor.GOLD + "Seleccionar Recurso")) {

            e.setCancelled(true);

            if (name.contains("Hierro")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.IRON);
            }

            if (name.contains("Oro")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.GOLD);
            }

            if (name.contains("Esmeralda")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.EMERALD);
            }

            if (name.contains("Carbón")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.COAL);
            }

            if (name.contains("Madera")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.WOOD);
            }

            if (name.contains("Sandías")) {
                plugin.setSetupType(player.getUniqueId(), SetupType.MELON);
            }

            player.sendMessage(ChatColor.YELLOW + "Rompe el bloque del recurso para guardarlo.");
            player.closeInventory();
        }
    }
}
