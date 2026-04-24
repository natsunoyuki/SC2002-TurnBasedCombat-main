package engine;

import combatants.Enemy;

import java.util.ArrayList;
import java.util.List;

public class LevelConfig {
    private final Difficulty difficulty;
    private final List<Enemy> initialEnemies;
    private final List<Enemy> backupEnemies;

    public LevelConfig(Difficulty difficulty, List<Enemy> initialEnemies, List<Enemy> backupEnemies) {
        this.difficulty = difficulty;
        this.initialEnemies = new ArrayList<>(initialEnemies);
        this.backupEnemies = new ArrayList<>(backupEnemies);
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }

    public List<Enemy> getInitialEnemies() {
        return new ArrayList<>(initialEnemies);
    }

    public List<Enemy> getBackupEnemies() {
        return new ArrayList<>(backupEnemies);
    }
}