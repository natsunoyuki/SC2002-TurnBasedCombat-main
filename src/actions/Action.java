package actions;

import combatants.Combatant;
import engine.BattleContext;

public interface Action {
    String getName();
    void execute(Combatant actor, Combatant target, BattleContext context);
}