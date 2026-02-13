package me.dqrmatico.annihilation.listeners;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.team.GameTeam;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class TeamGUIListener implements Listener {

    private final Annihilation plugin;

    public TeamGUIListener(Annihilation plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (e.getView().getTitle() == null) return;
        if (!e.getView().getTitle().equals(ChatColor.GOLD + "Selecciona tu equipo")) return;

        e.setCancelled(true);

        if (e.getCurrentItem() == null) return;
        if (!e.getCurrentItem().hasItemMeta()) return;

        Player player = (Player) e.getWhoClicked();
        String name = e.getCurrentItem().getItemMeta().getDisplayName();

        for (GameTeam team : GameTeam.values()) {
            if (name.contains(team.getName())) {

                plugin.getTeamManager().setTeam(player, team);
                player.sendMessage(team.getColor() + "Te uniste al equipo " + team.getName());
                player.closeInventory();
            }
        }
    }
}
