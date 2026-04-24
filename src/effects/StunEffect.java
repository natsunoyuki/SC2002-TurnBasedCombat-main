package effects;

public class StunEffect extends StatusEffect {
    public StunEffect(int turns) {
        super("Stun", turns);
    }

    @Override
    public boolean preventsAction() {
        return true;
    }
}