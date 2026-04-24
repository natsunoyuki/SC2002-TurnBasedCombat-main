package passives;

import combatants.Combatant;
import combatants.Enemy;
import combatants.Wolf;
import effects.WolfPackAttackEffect;
import engine.BattleContext;

public class WolfPackPassive implements PassiveAbility {

    public String getName() {
        return "Pack Hunter";
    }

    public void onTurnStart(Combatant owner, BattleContext context) {
        boolean anotherWolfAlive = false;

        for (Enemy enemy : context.getAliveEnemies()) {
            if (enemy != owner && enemy instanceof Wolf) {
                anotherWolfAlive = true;
                break;
            }
        }

        boolean hasBuff = owner.getStatusEffects().stream()
                .anyMatch(e -> e instanceof WolfPackAttackEffect);

        if (anotherWolfAlive && !hasBuff) {
            owner.addStatusEffect(new WolfPackAttackEffect(2));
        }
    }
}
