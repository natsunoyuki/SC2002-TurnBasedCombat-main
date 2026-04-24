package effects;

public class WarriorLowHpDefenseEffect extends StatusEffect {

    public WarriorLowHpDefenseEffect() {
        super("Warrior Low HP DEF Passive", 1);
    }

    public int getDefenseModifier() {
        return 5;
    }

    public boolean isPermanent() {
        return true;
    }
}
