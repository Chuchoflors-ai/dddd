package me.dqrmatico.annihilation.game;

import me.dqrmatico.annihilation.Annihilation;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;

import java.util.HashMap;
import java.util.Map;

public class GameManager {

    private GameState gameState = GameState.LOBBY;

    private boolean countdownRunning = false;
    private int countdownTime = 30;

    // =========================
    // 🔥 MAPA ACTUAL
    // =========================

    private String currentMap = null;

    // =========================
    // 🔥 NEXUS SYSTEM
    // =========================

    private final Map<String, Integer> nexusHealth = new HashMap<>();

    // =========================
    // 🔥 PHASE SYSTEM
    // =========================

    private int currentPhase = 1;
    private int phaseTime = 600; // 10 minutos (600s)

    public GameManager() {

        // Vida inicial nexos
        nexusHealth.put("RED", 75);
        nexusHealth.put("BLUE", 75);
        nexusHealth.put("GREEN", 75);
        nexusHealth.put("YELLOW", 75);
    }

    // =========================
    // GAME STATE
    // =========================

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState state) {
        this.gameState = state;
    }

    public boolean isLobby() {
        return gameState == GameState.LOBBY || gameState == GameState.COUNTDOWN;
    }

    // 🔥 NUEVO
    public boolean isInGame() {
        return gameState == GameState.INGAME;
    }

    public boolean isInCountdown() {
        return gameState == GameState.COUNTDOWN;
    }

    // =========================
    // 🔥 MAPA ACTUAL
    // =========================

    public String getCurrentMap() {
        return currentMap;
    }

    public void setCurrentMap(String map) {
        this.currentMap = map;
    }

    // =========================
    // COUNTDOWN
    // =========================

    public boolean isCountdownRunning() {
        return countdownRunning;
    }

    public void setCountdownRunning(boolean value) {
        this.countdownRunning = value;
    }

    public int getCountdownTime() {
        return countdownTime;
    }

    public void setCountdownTime(int time) {
        this.countdownTime = time;
    }

    public void startCountdown() {

        if (countdownRunning) return;

        setGameState(GameState.COUNTDOWN);
        setCountdownRunning(true);
        setCountdownTime(30);

        new CountdownTask(Annihilation.getInstance())
                .runTaskTimer(Annihilation.getInstance(), 0L, 20L);
    }

    // =========================
    // 🔥 NEXUS METHODS
    // =========================

    public int getNexusHealth(String team) {
        return nexusHealth.getOrDefault(team, 0);
    }

    public boolean isNexusAlive(String team) {
        return getNexusHealth(team) > 0;
    }

    public void damageNexus(String team, int amount) {

        int health = nexusHealth.getOrDefault(team, 0);
        health -= amount;

        if (health <= 0) {
            health = 0;
            Bukkit.broadcastMessage(ChatColor.RED +
                    "El Nexo " + team + " ha sido destruido!");
        } else {

            if (health == 50 || health == 25 || health == 10) {
                Bukkit.broadcastMessage(ChatColor.YELLOW +
                        "El Nexo " + team + " está en " + health + " de vida!");
            }
        }

        nexusHealth.put(team, health);
    }

    public Map<String, Integer> getAllNexus() {
        return nexusHealth;
    }

    public void resetNexus() {
        nexusHealth.put("RED", 75);
        nexusHealth.put("BLUE", 75);
        nexusHealth.put("GREEN", 75);
        nexusHealth.put("YELLOW", 75);
    }

    // =========================
    // 🔥 PHASE SYSTEM
    // =========================

    public int getCurrentPhase() {
        return currentPhase;
    }

    public int getPhaseTime() {
        return phaseTime;
    }

    public void setPhaseTime(int time) {
        this.phaseTime = time;
    }

    public void startPhases() {

        currentPhase = 1;
        phaseTime = 600;

        new PhaseTask(Annihilation.getInstance())
                .runTaskTimer(Annihilation.getInstance(), 0L, 20L);
    }

    public void nextPhase() {

        if (currentPhase >= 5) return;

        currentPhase++;
        phaseTime = 600;

        Bukkit.broadcastMessage(ChatColor.GOLD +
                "Fase " + currentPhase + " iniciada!");
    }

    // 🔥 NUEVO (para futuro control PVP por fase)
    public boolean isPhasePVPEnabled() {
        return currentPhase >= 2;
    }

    // 🔥 NUEVO FINALIZAR PARTIDA
    public void endGame() {

        setGameState(GameState.LOBBY);
        currentMap = null;
        resetNexus();
        currentPhase = 1;
        phaseTime = 600;
        countdownRunning = false;
    }
}
