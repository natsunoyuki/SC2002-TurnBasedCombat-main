package effects;

import combatants.Combatant;
import engine.BattleContext;

public abstract class StatusEffect {
    private final String name;
    private int remainingTurns;

    protected StatusEffect(String name, int remainingTurns) {
        this.name = name;
        this.remainingTurns = remainingTurns;
    }

    public String getName() {
        return name;
    }

    public int getRemainingTurns() {
        return remainingTurns;
    }

    public boolean isExpired() {
        return remainingTurns <= 0;
    }

    public boolean preventsAction() {
        return false;
    }

    public int getAttackModifier() {
        return 0;
    }

    public int getDefenseModifier() {
        return 0;
    }

    public int modifyIncomingDamage(int damage) {
        return damage;
    }

    public void onTurnStart(Combatant owner, BattleContext context) {
        // default no-op
    }

    public void onTurnEnd(Combatant owner, BattleContext context) {
        // default no-op
    }

    public void onRoundEnd(Combatant owner, BattleContext context) {
        if (!isPermanent()) {
            remainingTurns--;
        }
    }
    public int getSpeedModifier() {
        return 0;
    }

    public boolean isPermanent() {
        return false;
    }
}
