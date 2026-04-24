package combatants;

import strategy.BasicAttackStrategy;
import passives.WolfPackPassive;

public class Wolf extends Enemy {
    public Wolf(String name) {
        super(name, 40, 45, 5, 35, new BasicAttackStrategy());
        addPassiveAbility(new WolfPackPassive());
    }
}
