package me.dqrmatico.annihilation.map;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;

public class SetupModeListener implements Listener {

    private final Annihilation plugin;

    public SetupModeListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onBreak(BlockBreakEvent e) {

        Player player = e.getPlayer();

        if (!plugin.isSetupPlayer(player.getUniqueId())) return;

        SetupType type = plugin.getSetupType(player.getUniqueId());
        if (type == SetupType.NONE) return;

        e.setCancelled(true);

        String mapName = player.getWorld().getName();
        Location loc = e.getBlock().getLocation();

        switch (type) {

            // ===== NEXUS =====

            case NEXUS_RED:
                plugin.getMapSetupManager().saveLocation(mapName, "nexus.red", loc);
                player.sendMessage(ChatColor.RED + "Nexus Rojo seteado.");
                break;

            case NEXUS_BLUE:
                plugin.getMapSetupManager().saveLocation(mapName, "nexus.blue", loc);
                player.sendMessage(ChatColor.BLUE + "Nexus Azul seteado.");
                break;

            case NEXUS_GREEN:
                plugin.getMapSetupManager().saveLocation(mapName, "nexus.green", loc);
                player.sendMessage(ChatColor.GREEN + "Nexus Verde seteado.");
                break;

            case NEXUS_YELLOW:
                plugin.getMapSetupManager().saveLocation(mapName, "nexus.yellow", loc);
                player.sendMessage(ChatColor.YELLOW + "Nexus Amarillo seteado.");
                break;

            // ===== SPAWNS MULTIPLES =====

            case SPAWN_RED:
                plugin.getMapSetupManager().addSpawn(mapName, "red", loc);
                player.sendMessage(ChatColor.RED + "Spawn Rojo agregado.");
                break;

            case SPAWN_BLUE:
                plugin.getMapSetupManager().addSpawn(mapName, "blue", loc);
                player.sendMessage(ChatColor.BLUE + "Spawn Azul agregado.");
                break;

            case SPAWN_GREEN:
                plugin.getMapSetupManager().addSpawn(mapName, "green", loc);
                player.sendMessage(ChatColor.GREEN + "Spawn Verde agregado.");
                break;

            case SPAWN_YELLOW:
                plugin.getMapSetupManager().addSpawn(mapName, "yellow", loc);
                player.sendMessage(ChatColor.YELLOW + "Spawn Amarillo agregado.");
                break;

            // ===== GENERADORES MULTIPLES =====

            case IRON:
                plugin.getMapSetupManager().addGenerator(mapName, "iron", loc);
                player.sendMessage(ChatColor.GRAY + "Generador Hierro agregado.");
                break;

            case GOLD:
                plugin.getMapSetupManager().addGenerator(mapName, "gold", loc);
                player.sendMessage(ChatColor.GOLD + "Generador Oro agregado.");
                break;

            case EMERALD:
                plugin.getMapSetupManager().addGenerator(mapName, "emerald", loc);
                player.sendMessage(ChatColor.GREEN + "Generador Esmeralda agregado.");
                break;

            case COAL:
                plugin.getMapSetupManager().addGenerator(mapName, "coal", loc);
                player.sendMessage(ChatColor.DARK_GRAY + "Generador Carbón agregado.");
                break;

            case WOOD:
                plugin.getMapSetupManager().addGenerator(mapName, "wood", loc);
                player.sendMessage(ChatColor.YELLOW + "Generador Madera agregado.");
                break;

            case MELON:
                plugin.getMapSetupManager().addGenerator(mapName, "melon", loc);
                player.sendMessage(ChatColor.GREEN + "Generador Sandía agregado.");
                break;
        }
    }
}
