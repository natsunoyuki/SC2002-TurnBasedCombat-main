package passives;

import combatants.Combatant;
import effects.GoblinSpeedEffect;
import engine.BattleContext;

public class GoblinOutnumberedPassive implements PassiveAbility {

    public String getName() {
        return "Desperate Agility";
    }

    public void onTurnStart(Combatant owner, BattleContext context) {
        int aliveEnemies = context.getAliveEnemies().size();

        boolean outnumbered = aliveEnemies <= 1;
        boolean hasBuff = owner.getStatusEffects().stream()
                .anyMatch(e -> e instanceof GoblinSpeedEffect);

        if (outnumbered && !hasBuff) {
            owner.addStatusEffect(new GoblinSpeedEffect(2));
        }
    }
}
