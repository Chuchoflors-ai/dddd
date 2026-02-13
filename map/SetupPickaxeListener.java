package me.dqrmatico.annihilation.map;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.gui.SetupConfigMainGUI;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class SetupPickaxeListener implements Listener {

    private final Annihilation plugin;

    public SetupPickaxeListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {

        Player player = e.getPlayer();

        // Solo si está configurando mapa
        if (!plugin.isSetupPlayer(player.getUniqueId())) return;

        // Solo click derecho
        if (!e.getAction().toString().contains("RIGHT_CLICK")) return;

        ItemStack item = player.getItemInHand();
        if (item == null) return;

        // Debe ser pico de diamante
        if (item.getType() != Material.DIAMOND_PICKAXE) return;

        if (!item.hasItemMeta()) return;

        ItemMeta meta = item.getItemMeta();
        if (!meta.hasDisplayName()) return;

        // Nombre exacto del pico especial
        if (!meta.getDisplayName().equals("§c§lANII CONFIG TOOL")) return;

        // Abrir menú configuración
        SetupConfigMainGUI.open(player);
    }
}
