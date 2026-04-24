package strategy;

import actions.Action;
import combatants.Enemy;
import engine.BattleContext;

public interface EnemyActionStrategy {
    Action chooseAction(Enemy enemy, BattleContext context);
}