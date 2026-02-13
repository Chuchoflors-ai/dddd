package me.dqrmatico.annihilation.commands;

import me.dqrmatico.annihilation.Annihilation;
import me.dqrmatico.annihilation.game.GameState;
import me.dqrmatico.annihilation.gui.SetupMenuGUI;
import me.dqrmatico.annihilation.gui.SetupSaveGUI;
import me.dqrmatico.annihilation.listeners.MapVoteListener;
import me.dqrmatico.annihilation.team.GameTeam;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.WorldCreator;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class AnniCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {

        if (!(sender instanceof Player)) return true;

        Player player = (Player) sender;
        Annihilation plugin = Annihilation.getInstance();

        // =========================
        // /anni iniciar
        // =========================

        if (args.length > 0 && args[0].equalsIgnoreCase("iniciar")) {

            if (plugin.getGameManager().getGameState() == GameState.INGAME) {
                player.sendMessage(ChatColor.RED + "La partida ya está iniciada.");
                return true;
            }

            String mapName = MapVoteListener.getWinningMap();

            if (mapName == null) {
                player.sendMessage(ChatColor.RED + "No hay mapa votado.");
                return true;
            }

            // 🔥 Cargar mundo
            World world = Bukkit.getWorld(mapName);

            if (world == null) {
                world = Bukkit.createWorld(new WorldCreator(mapName));
            }

            if (world == null) {
                player.sendMessage(ChatColor.RED + "No se pudo cargar el mapa.");
                return true;
            }

            // 🔥 IMPORTANTE → hacerlo final para usar en lambda
            final World finalWorld = world;

            // 🔥 Guardar mapa actual
            plugin.getGameManager().setCurrentMap(mapName);

            // 🔥 Resetear nexos
            plugin.getGameManager().resetNexus();

            // 🔥 Cambiar estado
            plugin.getGameManager().setGameState(GameState.INGAME);
            plugin.getGameManager().setCountdownRunning(false);

            // 🔥 Iniciar fases
            plugin.getGameManager().startPhases();

            // 🔥 Resetear votos
            MapVoteListener.resetVotes();

            // 🔥 TELEPORTAR JUGADORES
            Bukkit.getOnlinePlayers().forEach(p -> {

                p.getInventory().clear();
                p.getInventory().setArmorContents(null);

                GameTeam team = plugin.getTeamManager().getTeam(p);

                Location spawnToUse = null;

                if (team != null) {
                    spawnToUse = plugin.getMapSetupManager()
                            .getRandomTeamSpawn(mapName, team.name());
                }

                // Si no tiene equipo o no hay spawn configurado → usar spawn del mundo
                if (spawnToUse == null) {
                    spawnToUse = finalWorld.getSpawnLocation();
                }

                p.teleport(spawnToUse);

                // Dar kit
                plugin.getKitManager().giveKit(p);

                // Scoreboard de partida
                plugin.getScoreboardManager().setGameBoard(p);
            });

            Bukkit.broadcastMessage(ChatColor.GREEN +
                    "La partida comenzó en el mapa " + mapName + "!");

            return true;
        }

        // =========================
        // Si está configurando mapa
        // =========================

        if (plugin.isSetupPlayer(player.getUniqueId())) {
            SetupSaveGUI.open(player);
            return true;
        }

        // =========================
        // Menú normal
        // =========================

        SetupMenuGUI.open(player);
        return true;
    }
}
