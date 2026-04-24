package combatants;
import passives.WarriorLowHpDefensePassive;
import skills.ShieldBashSkill;

public class Warrior extends Player {
    public Warrior() {
        super("Warrior", 260, 40, 20, 30, new ShieldBashSkill());
        addPassiveAbility(new WarriorLowHpDefensePassive());
    }
}
