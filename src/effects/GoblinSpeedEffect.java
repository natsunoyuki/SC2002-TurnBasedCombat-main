package effects;

public class GoblinSpeedEffect extends StatusEffect {

    public GoblinSpeedEffect(int turns) {
        super("Goblin SPD Buff Passive", turns);
    }

    public int getSpeedModifier() {
        return 5;
    }
}
