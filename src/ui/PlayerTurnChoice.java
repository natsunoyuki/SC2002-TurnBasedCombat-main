package ui;

import actions.Action;
import combatants.Combatant;
import items.Item;

public class PlayerTurnChoice {
    private final Action action;
    private final Combatant target;
    private final Item item;

    public PlayerTurnChoice(Action action, Combatant target, Item item) {
        this.action = action;
        this.target = target;
        this.item = item;
    }

    public Action getAction() {
        return action;
    }

    public Combatant getTarget() {
        return target;
    }

    public Item getItem() {
        return item;
    }
}