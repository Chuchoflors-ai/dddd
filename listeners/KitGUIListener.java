package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.kit.KitType;
import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;

public class KitGUIListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (!e.getView().getTitle().equals(ChatColor.LIGHT_PURPLE + "Seleccionar Kit"))
            return;

        e.setCancelled(true);

        if (e.getCurrentItem() == null) return;
        if (!e.getCurrentItem().hasItemMeta()) return;

        Player player = (Player) e.getWhoClicked();

        String name = ChatColor.stripColor(
                e.getCurrentItem().getItemMeta().getDisplayName());

        if (name.equalsIgnoreCase("Warrior")) {
            Annihilation.getInstance().getKitManager().setKit(player, KitType.WARRIOR);
        }

        if (name.equalsIgnoreCase("Archer")) {
            Annihilation.getInstance().getKitManager().setKit(player, KitType.ARCHER);
        }

        if (name.equalsIgnoreCase("Miner")) {
            Annihilation.getInstance().getKitManager().setKit(player, KitType.MINER);
        }

        player.sendMessage(ChatColor.GREEN + "Has seleccionado el kit " + name);
        player.closeInventory();
    }
}
