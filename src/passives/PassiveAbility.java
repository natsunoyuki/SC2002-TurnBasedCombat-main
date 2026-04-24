package passives;

import combatants.Combatant;
import engine.BattleContext;

public interface PassiveAbility {
    String getName();

    default void onTurnStart(Combatant owner, BattleContext context) {}
    default void onTurnEnd(Combatant owner, BattleContext context) {}
    default void onSkillUsed(Combatant owner, BattleContext context) {}
}
