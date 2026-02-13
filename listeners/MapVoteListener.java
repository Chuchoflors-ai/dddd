package me.dqrmatico.annihilation.listeners;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MapVoteListener implements Listener {

    private static final Map<String, Integer> votes = new HashMap<>();
    private static final Map<UUID, String> playerVotes = new HashMap<>();

    @EventHandler
    public void onClick(InventoryClickEvent e) {

        if (!e.getView().getTitle().equals(ChatColor.GOLD + "Votar Mapa"))
            return;

        e.setCancelled(true);

        if (e.getCurrentItem() == null) return;
        if (!e.getCurrentItem().hasItemMeta()) return;

        Player player = (Player) e.getWhoClicked();
        UUID uuid = player.getUniqueId();

        String map = ChatColor.stripColor(
                e.getCurrentItem().getItemMeta().getDisplayName());

        // Quitar voto anterior si tenía
        if (playerVotes.containsKey(uuid)) {
            String oldMap = playerVotes.get(uuid);
            votes.put(oldMap, votes.getOrDefault(oldMap, 1) - 1);
        }

        playerVotes.put(uuid, map);
        votes.put(map, votes.getOrDefault(map, 0) + 1);

        player.sendMessage(ChatColor.GREEN + "Has votado por: " + map);
        player.closeInventory();
    }

    public static String getWinningMap() {

        String winner = null;
        int max = 0;

        for (String map : votes.keySet()) {
            if (votes.get(map) > max) {
                max = votes.get(map);
                winner = map;
            }
        }

        return winner;
    }

    public static void resetVotes() {
        votes.clear();
        playerVotes.clear();
    }
}
