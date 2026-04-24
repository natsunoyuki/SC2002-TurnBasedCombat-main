package combatants;

import skills.ArcaneBlastSkill;
import passives.WizardSkillPassive;

public class Wizard extends Player {
    public Wizard() {
        super("Wizard", 200, 50, 10, 20, new ArcaneBlastSkill());
        addPassiveAbility(new WizardSkillPassive());
    }
}
