package effects;

public class WolfPackAttackEffect extends StatusEffect {

    public WolfPackAttackEffect(int turns) {
        super("Wolf Pack ATK Passive", turns);
    }

    public int getAttackModifier() {
        return 5;
    }
}
