package actions;

import combatants.Combatant;
import effects.DefendBuffEffect;
import engine.BattleContext;

public class DefendAction implements Action {
    @Override
    public String getName() {
        return "Defend";
    }

    @Override
    public void execute(Combatant actor, Combatant target, BattleContext context) {
        if (actor == null || !actor.isAlive()) return;
        actor.addStatusEffect(new DefendBuffEffect(2));
    }
}