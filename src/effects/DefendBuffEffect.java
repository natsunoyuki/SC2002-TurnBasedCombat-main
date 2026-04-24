package effects;

public class DefendBuffEffect extends StatusEffect {
    public DefendBuffEffect(int turns) {
        super("Defend Buff", turns);
    }

    @Override
    public int getDefenseModifier() {
        return 10;
    }
}