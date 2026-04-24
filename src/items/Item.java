package items;

import combatants.Combatant;
import combatants.Player;
import engine.BattleContext;

public abstract class Item {
    private final String name;
    private boolean consumed;

    protected Item(String name) {
        this.name = name;
        this.consumed = false;
    }

    public String getName() {
        return name;
    }

    public boolean isConsumed() {
        return consumed;
    }

    protected void markConsumed() {
        consumed = true;
    }

    public abstract void use(Player user, Combatant target, BattleContext context);
}
