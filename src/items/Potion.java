package items;

import combatants.Combatant;
import combatants.Player;
import engine.BattleContext;

public class Potion extends Item {
    public Potion() {
        super("Potion");
    }

    @Override
    public void use(Player user, Combatant target, BattleContext context) {
        if (isConsumed()) return;
        user.heal(100);
        markConsumed();
    }
}
