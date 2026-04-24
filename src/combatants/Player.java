package combatants;

import items.Inventory;
import skills.Skill;

public abstract class Player extends Combatant {
    private final Inventory inventory;
    private final Skill specialSkill;
    private int skillCooldownRemaining;

    protected Player(String name, int maxHp, int attack, int defense, int speed, Skill specialSkill) {
        super(name, maxHp, attack, defense, speed);
        this.inventory = new Inventory();
        this.specialSkill = specialSkill;
        this.skillCooldownRemaining = 0;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Skill getSpecialSkill() {
        return specialSkill;
    }

    public int getSkillCooldownRemaining() {
        return skillCooldownRemaining;
    }

    public boolean isSkillReady() {
        return skillCooldownRemaining == 0;
    }

    // important: cooldown decreases at the START of the player's turn
    public void reduceCooldownAtTurnStart() {
        if (skillCooldownRemaining > 0) {
            skillCooldownRemaining--;
        }
    }

    public void startSkillCooldown() {
        this.skillCooldownRemaining = specialSkill.getCooldownTurns();
    }
}