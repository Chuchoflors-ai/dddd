package me.dqrmatico.annihilation.kit;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.team.GameTeam;
import org.bukkit.ChatColor;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class KitManager {

    private final Map<UUID, KitType> playerKits = new HashMap<>();

    public void setKit(Player player, KitType kit) {
        playerKits.put(player.getUniqueId(), kit);
    }

    public KitType getKit(Player player) {
        return playerKits.getOrDefault(player.getUniqueId(), KitType.WARRIOR);
    }

    public void giveKit(Player player) {

        // Limpiar inventario completamente
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);

        GameTeam team = Annihilation.getInstance()
                .getTeamManager()
                .getTeam(player);

        // 🔥 SI NO TIENE EQUIPO NO DAR ARMADURA
        if (team == null) return;

        giveTeamArmor(player, team);

        KitType kit = getKit(player);

        switch (kit) {

            case WARRIOR:
                player.getInventory().addItem(mark(new ItemStack(Material.IRON_SWORD)));
                player.getInventory().addItem(mark(new ItemStack(Material.COOKED_BEEF, 8)));
                break;

            case ARCHER:
                player.getInventory().addItem(mark(new ItemStack(Material.BOW)));
                player.getInventory().addItem(mark(new ItemStack(Material.ARROW, 16)));
                player.getInventory().addItem(mark(new ItemStack(Material.COOKED_BEEF, 6)));
                break;

            case MINER:
                player.getInventory().addItem(mark(new ItemStack(Material.IRON_PICKAXE)));
                player.getInventory().addItem(mark(new ItemStack(Material.STONE, 32)));
                player.getInventory().addItem(mark(new ItemStack(Material.COOKED_BEEF, 6)));
                break;
        }
    }

    // =========================
    // ARMADURA POR EQUIPO
    // =========================

    private void giveTeamArmor(Player player, GameTeam team) {

        Color color = Color.WHITE;

        switch (team.name()) {
            case "RED": color = Color.RED; break;
            case "BLUE": color = Color.BLUE; break;
            case "GREEN": color = Color.GREEN; break;
            case "YELLOW": color = Color.YELLOW; break;
        }

        player.getInventory().setHelmet(createArmor(Material.LEATHER_HELMET, color));
        player.getInventory().setChestplate(createArmor(Material.LEATHER_CHESTPLATE, color));
        player.getInventory().setLeggings(createArmor(Material.LEATHER_LEGGINGS, color));
        player.getInventory().setBoots(createArmor(Material.LEATHER_BOOTS, color));
    }

    private ItemStack createArmor(Material material, Color color) {

        ItemStack item = new ItemStack(material);

        if (!(item.getItemMeta() instanceof LeatherArmorMeta))
            return item;

        LeatherArmorMeta meta = (LeatherArmorMeta) item.getItemMeta();

        meta.setColor(color);
        meta.setDisplayName(ChatColor.GRAY + "KIT_ITEM"); // Marca interna

        item.setItemMeta(meta);

        return item;
    }

    private ItemStack mark(ItemStack item) {

        if (item == null) return null;

        ItemMeta meta = item.getItemMeta();

        if (meta == null) return item;

        meta.setDisplayName(ChatColor.GRAY + "KIT_ITEM");
        item.setItemMeta(meta);

        return item;
    }

    public boolean isKitItem(ItemStack item) {

        if (item == null) return false;
        if (!item.hasItemMeta()) return false;
        if (!item.getItemMeta().hasDisplayName()) return false;

        return item.getItemMeta().getDisplayName()
                .equals(ChatColor.GRAY + "KIT_ITEM");
    }
}
