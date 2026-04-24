package items;

import combatants.Combatant;
import combatants.Player;
import effects.SmokeBombInvulnerabilityEffect;
import engine.BattleContext;

public class SmokeBomb extends Item {
    public SmokeBomb() {
        super("Smoke Bomb");
    }

    @Override
    public void use(Player user, Combatant target, BattleContext context) {
        if (isConsumed()) return;
        user.addStatusEffect(new SmokeBombInvulnerabilityEffect(2));
        markConsumed();
    }
}
