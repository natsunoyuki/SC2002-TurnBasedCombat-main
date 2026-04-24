package combatants;

import strategy.EnemyActionStrategy;

public abstract class Enemy extends Combatant {
    private final EnemyActionStrategy actionStrategy;

    protected Enemy(String name, int maxHp, int attack, int defense, int speed,
                    EnemyActionStrategy actionStrategy) {
        super(name, maxHp, attack, defense, speed);
        this.actionStrategy = actionStrategy;
    }

    public EnemyActionStrategy getActionStrategy() {
        return actionStrategy;
    }
}