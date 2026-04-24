package skills;

import combatants.Combatant;
import combatants.Player;
import effects.StunEffect;
import engine.BattleContext;

public class ShieldBashSkill extends Skill {
    public ShieldBashSkill() {
        super("Shield Bash", 3);
    }

    @Override
    public void use(Player user, Combatant target, BattleContext context) {
        if (target == null || !target.isAlive()) return;

        int damage = Math.max(0, user.getAttack() - target.getDefense());
        target.takeDamage(damage);

        if (target.isAlive()) {
            target.addStatusEffect(new StunEffect(2));
        }
    }
}
