package engine;

import combatants.Enemy;
import combatants.Goblin;
import combatants.Wolf;

import java.util.ArrayList;
import java.util.List;

public class LevelFactory {

    public LevelConfig createLevel(Difficulty difficulty) {
        List<Enemy> initial = new ArrayList<>();
        List<Enemy> backup = new ArrayList<>();

        switch (difficulty) {
            case EASY -> {
                initial.add(new Goblin("Goblin A"));
                initial.add(new Goblin("Goblin B"));
                initial.add(new Goblin("Goblin C"));
            }
            case MEDIUM -> {
                initial.add(new Goblin("Goblin"));
                initial.add(new Wolf("Wolf"));
                backup.add(new Wolf("Wolf A"));
                backup.add(new Wolf("Wolf B"));
            }
            case HARD -> {
                initial.add(new Goblin("Goblin A"));
                initial.add(new Goblin("Goblin B"));
                backup.add(new Goblin("Goblin C"));
                backup.add(new Wolf("Wolf A"));
                backup.add(new Wolf("Wolf B"));
            }
        }

        return new LevelConfig(difficulty, initial, backup);
    }
}