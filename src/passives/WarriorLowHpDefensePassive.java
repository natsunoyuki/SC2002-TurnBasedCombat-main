package passives;

import combatants.Combatant;
import effects.WarriorLowHpDefenseEffect;
import engine.BattleContext;

public class WarriorLowHpDefensePassive implements PassiveAbility {

    @Override
    public String getName() {
        return "Last Stand";
    }

    @Override
    public void onTurnStart(Combatant owner, BattleContext context) {
        boolean hasBuff = owner.getStatusEffects().stream()
                .anyMatch(e -> e instanceof WarriorLowHpDefenseEffect);

        double hpRatio = (double) owner.getCurrentHp() / owner.getMaxHp();

        if (hpRatio < 0.30 && !hasBuff) {
            owner.addStatusEffect(new WarriorLowHpDefenseEffect());
        }
    }
}
