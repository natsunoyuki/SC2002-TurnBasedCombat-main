package effects;

public class WizardAttackBuffEffect extends StatusEffect {

    public WizardAttackBuffEffect(int turns) {
        super("Wizard ATK Buff Passive", turns);
    }

    public int getAttackModifier() {
        return 5;
    }
}
