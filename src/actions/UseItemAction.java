package actions;

import combatants.Combatant;
import combatants.Player;
import engine.BattleContext;
import items.Item;

public class UseItemAction implements Action {
    private final Item item;

    public UseItemAction(Item item) {
        this.item = item;
    }

    @Override
    public String getName() {
        return "Use Item: " + item.getName();
    }

    @Override
    public void execute(Combatant actor, Combatant target, BattleContext context) {
        if (!(actor instanceof Player player)) return;
        if (item == null || item.isConsumed()) return;
        item.use(player, target, context);
    }
}