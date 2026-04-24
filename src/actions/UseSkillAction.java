package actions;

import combatants.Combatant;
import combatants.Player;
import engine.BattleContext;

public class UseSkillAction implements Action {
    @Override
    public String getName() {
        return "Use Skill";
    }

    @Override
    public void execute(Combatant actor, Combatant target, BattleContext context) {
        if (!(actor instanceof Player player)) return;
        if (!player.isSkillReady()) return;

        player.getSpecialSkill().use(player, target, context);
        player.startSkillCooldown();
    }
}