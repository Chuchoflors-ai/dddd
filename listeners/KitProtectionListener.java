package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;

public class KitProtectionListener implements Listener {

    private final Annihilation plugin = Annihilation.getInstance();

    // ❌ NO DROPEAR
    @EventHandler
    public void onDrop(PlayerDropItemEvent e) {

        if (plugin.getKitManager().isKitItem(e.getItemDrop().getItemStack())) {
            e.setCancelled(true);
            e.getItemDrop().remove();
        }
    }

    // ❌ NO METER EN COFRES
    @EventHandler
    public void onInventoryClick(InventoryClickEvent e) {

        if (e.getCurrentItem() == null) return;

        if (plugin.getKitManager().isKitItem(e.getCurrentItem())) {

            // Si el inventario no es del jugador
            if (!(e.getClickedInventory().getHolder() instanceof Player)) {
                e.setCancelled(true);
            }
        }
    }

    // 🔥 ARMADURA VUELVE AL MORIR
    @EventHandler
    public void onDeath(PlayerDeathEvent e) {

        Player player = e.getEntity();

        // Quitar drops del kit
        e.getDrops().removeIf(item ->
                plugin.getKitManager().isKitItem(item));

        // Re-dar kit 2 ticks después
        plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
            plugin.getKitManager().giveKit(player);
        }, 2L);
    }
}
