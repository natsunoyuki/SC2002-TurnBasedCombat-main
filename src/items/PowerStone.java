package items;

import combatants.Combatant;
import combatants.Player;
import engine.BattleContext;

public class PowerStone extends Item {
    public PowerStone() {
        super("Power Stone");
    }

    @Override
    public void use(Player user, Combatant target, BattleContext context) {
        if (isConsumed()) return;
        user.getSpecialSkill().useWithoutCooldown(user, target, context);
        markConsumed();
    }
}
