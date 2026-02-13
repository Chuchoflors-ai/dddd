package me.dqrmatico.annihilation;

import me.dqrmatico.annihilation.commands.AnniCommand;
import me.dqrmatico.annihilation.files.ConfigManager;
import me.dqrmatico.annihilation.files.SetupFileManager;
import me.dqrmatico.annihilation.game.GameManager;
import me.dqrmatico.annihilation.kit.KitManager;
import me.dqrmatico.annihilation.lobby.LobbyManager;
import me.dqrmatico.annihilation.map.MapSetupManager;
import me.dqrmatico.annihilation.map.SetupModeListener;
import me.dqrmatico.annihilation.map.SetupPickaxeListener;
import me.dqrmatico.annihilation.map.SetupType;
import me.dqrmatico.annihilation.listeners.*;
import me.dqrmatico.annihilation.scoreboard.ScoreboardManager;
import me.dqrmatico.annihilation.team.TeamManager;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.*;

public class Annihilation extends JavaPlugin {

    private static Annihilation instance;

    private GameManager gameManager;
    private TeamManager teamManager;
    private ConfigManager configManager;
    private ScoreboardManager scoreboardManager;
    private SetupFileManager setupFileManager;
    private MapSetupManager mapSetupManager;
    private LobbyManager lobbyManager;
    private KitManager kitManager;

    private final Set<UUID> setupPlayers = new HashSet<>();
    private final Map<UUID, SetupType> setupModes = new HashMap<>();

    @Override
    public void onEnable() {

        instance = this;

        getConfig().options().copyDefaults(true);
        saveDefaultConfig();

        if (!getDataFolder().exists()) {
            getDataFolder().mkdirs();
        }

        gameManager = new GameManager();
        teamManager = new TeamManager();
        configManager = new ConfigManager(this);
        scoreboardManager = new ScoreboardManager(this);
        setupFileManager = new SetupFileManager(this);
        mapSetupManager = new MapSetupManager(this);
        lobbyManager = new LobbyManager();
        kitManager = new KitManager();

        getCommand("anni").setExecutor(new AnniCommand());

        // =========================
        // LISTENERS EXISTENTES
        // =========================

        getServer().getPluginManager().registerEvents(new JoinListener(this), this);
        getServer().getPluginManager().registerEvents(new GUIListener(), this);
        getServer().getPluginManager().registerEvents(new TeamGUIListener(this), this);
        getServer().getPluginManager().registerEvents(new SetupMenuListener(this), this);
        getServer().getPluginManager().registerEvents(new MapListListener(this), this);
        getServer().getPluginManager().registerEvents(new SetupModeListener(this), this);
        getServer().getPluginManager().registerEvents(new SetupSaveListener(this), this);
        getServer().getPluginManager().registerEvents(new SetupPickaxeListener(this), this);
        getServer().getPluginManager().registerEvents(new SetupConfigListener(this), this);

        // =========================
        // NUEVOS LISTENERS
        // =========================

        getServer().getPluginManager().registerEvents(new LobbyItemListener(), this);
        getServer().getPluginManager().registerEvents(new MapVoteListener(), this);
        getServer().getPluginManager().registerEvents(new KitGUIListener(), this);
        getServer().getPluginManager().registerEvents(new KitProtectionListener(), this);

        // 🔥 CORREGIDO — Respawn personalizado
        getServer().getPluginManager().registerEvents(new RespawnListener(this), this);

        getLogger().info("====================================");
        getLogger().info("Annihilation iniciado correctamente!");
        getLogger().info("Sistema Setup avanzado activo.");
        getLogger().info("Sistema de votación activo.");
        getLogger().info("Sistema de Kits activo.");
        getLogger().info("Protección de Kits activa.");
        getLogger().info("Sistema de Respawn activo.");
        getLogger().info("====================================");
    }

    @Override
    public void onDisable() {
        getLogger().info("Annihilation apagado correctamente.");
    }

    public static Annihilation getInstance() {
        return instance;
    }

    public GameManager getGameManager() {
        return gameManager;
    }

    public TeamManager getTeamManager() {
        return teamManager;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public ScoreboardManager getScoreboardManager() {
        return scoreboardManager;
    }

    public SetupFileManager getSetupFileManager() {
        return setupFileManager;
    }

    public MapSetupManager getMapSetupManager() {
        return mapSetupManager;
    }

    public LobbyManager getLobbyManager() {
        return lobbyManager;
    }

    public KitManager getKitManager() {
        return kitManager;
    }

    public void addSetupPlayer(UUID uuid) {
        setupPlayers.add(uuid);
    }

    public void removeSetupPlayer(UUID uuid) {
        setupPlayers.remove(uuid);
        setupModes.remove(uuid);
    }

    public boolean isSetupPlayer(UUID uuid) {
        return setupPlayers.contains(uuid);
    }

    public void setSetupType(UUID uuid, SetupType type) {
        setupModes.put(uuid, type);
    }

    public SetupType getSetupType(UUID uuid) {
        return setupModes.getOrDefault(uuid, SetupType.NONE);
    }
}
