package engine;

import combatants.Enemy;
import combatants.Player;

import java.util.ArrayList;
import java.util.List;

public class BattleContext {
    private final Player player;
    private final List<Enemy> enemies;
    private final List<Enemy> backupEnemies;
    private boolean backupSpawned;
    private int roundNumber;

    public BattleContext(Player player, List<Enemy> initialEnemies, List<Enemy> backupEnemies) {
        this.player = player;
        this.enemies = new ArrayList<>(initialEnemies);
        this.backupEnemies = new ArrayList<>(backupEnemies);
        this.backupSpawned = false;
        this.roundNumber = 1;
    }

    public Player getPlayer() {
        return player;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public List<Enemy> getAliveEnemies() {
        List<Enemy> alive = new ArrayList<>();
        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                alive.add(enemy);
            }
        }
        return alive;
    }

    public boolean isBattleOver() {
        return !player.isAlive() || (getAliveEnemies().isEmpty() && (backupSpawned || backupEnemies.isEmpty()));
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public void nextRound() {
        roundNumber++;
    }

    public boolean shouldSpawnBackup() {
        return getAliveEnemies().isEmpty() && !backupSpawned && !backupEnemies.isEmpty();
    }

    public void spawnBackupWave() {
        if (shouldSpawnBackup()) {
            enemies.addAll(backupEnemies);
            backupSpawned = true;
        }
    }

    public boolean isBackupSpawned() {
        return backupSpawned;
    }
}