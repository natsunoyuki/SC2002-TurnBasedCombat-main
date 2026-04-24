package passives;

import combatants.Combatant;
import effects.WizardAttackBuffEffect;
import engine.BattleContext;

public class WizardSkillPassive implements PassiveAbility {

    public String getName() {
        return "Arcane Momentum";
    }

    public void onSkillUsed(Combatant owner, BattleContext context) {
        owner.addStatusEffect(new WizardAttackBuffEffect(2));
    }
}
