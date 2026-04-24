package actions;

import combatants.Combatant;
import effects.StatusEffect;
import engine.BattleContext;

public class BasicAttackAction implements Action {
    @Override
    public String getName() {
        return "Basic Attack";
    }

    @Override
    public void execute(Combatant actor, Combatant target, BattleContext context) {
        if (actor == null || target == null || !actor.isAlive() || !target.isAlive()) return;

        int damage = Math.max(0, actor.getAttack() - target.getDefense());
        for (StatusEffect effect : target.getStatusEffects()) {
            damage = effect.modifyIncomingDamage(damage);
        }
        target.takeDamage(damage);
    }
}