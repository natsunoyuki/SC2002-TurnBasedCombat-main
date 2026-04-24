package combatants;

import strategy.BasicAttackStrategy;
import passives.GoblinOutnumberedPassive;

public class Goblin extends Enemy {
    public Goblin(String name) {
        super(name, 55, 35, 15, 25, new BasicAttackStrategy());
        addPassiveAbility(new GoblinOutnumberedPassive());
    }
}
