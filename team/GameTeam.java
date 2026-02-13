package me.dqrmatico.annihilation.team;

import org.bukkit.ChatColor;

public enum GameTeam {

    RED(ChatColor.RED, "Rojo"),
    BLUE(ChatColor.BLUE, "Azul"),
    GREEN(ChatColor.GREEN, "Verde"),
    YELLOW(ChatColor.YELLOW, "Amarillo");

    private final ChatColor color;
    private final String name;

    GameTeam(ChatColor color, String name) {
        this.color = color;
        this.name = name;
    }

    public ChatColor getColor() {
        return color;
    }

    public String getName() {
        return name;
    }
}
