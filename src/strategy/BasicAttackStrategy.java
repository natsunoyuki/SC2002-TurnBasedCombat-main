package strategy;

import actions.Action;
import actions.BasicAttackAction;
import combatants.Enemy;
import engine.BattleContext;

public class BasicAttackStrategy implements EnemyActionStrategy {
    @Override
    public Action chooseAction(Enemy enemy, BattleContext context) {
        return new BasicAttackAction();
    }
}