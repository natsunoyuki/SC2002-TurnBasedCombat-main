package skills;

import combatants.Player;
import engine.BattleContext;
import combatants.Combatant;

public abstract class Skill {
    private final String name;
    private final int cooldownTurns;

    protected Skill(String name, int cooldownTurns) {
        this.name = name;
        this.cooldownTurns = cooldownTurns;
    }

    public String getName() {
        return name;
    }

    public int getCooldownTurns() {
        return cooldownTurns;
    }

    public boolean requiresTarget() {
        return true;
    }

    public abstract void use(Player user, Combatant target, BattleContext context);

    public void useWithoutCooldown(Player user, Combatant target, BattleContext context) {
        use(user, target, context);
    }
}
