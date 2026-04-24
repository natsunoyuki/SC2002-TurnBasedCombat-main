package skills;

import combatants.Combatant;
import combatants.Enemy;
import combatants.Player;
import engine.BattleContext;

public class ArcaneBlastSkill extends Skill {
    public ArcaneBlastSkill() {
        super("Arcane Blast", 3);
    }

    @Override
    public boolean requiresTarget() {
        return false;
    }

    @Override
    public void use(Player user, Combatant ignoredTarget, BattleContext context) {
        for (Enemy enemy : context.getAliveEnemies()) {
            int beforeHp = enemy.getCurrentHp();
            int damage = Math.max(0, user.getAttack() - enemy.getDefense());
            enemy.takeDamage(damage);

            if (beforeHp > 0 && !enemy.isAlive()) {
                user.increaseAttack(10);
            }
        }
    }
}
