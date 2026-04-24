package combatants;

import effects.StatusEffect;
import engine.BattleContext;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import passives.PassiveAbility;

public abstract class Combatant {
    private final String name;
    private final int maxHp;
    private int currentHp;
    private int attack;
    private int defense;
    private final int speed;
    private final List<StatusEffect> statusEffects;
    private final List<PassiveAbility> passiveAbilities;

    protected Combatant(String name, int maxHp, int attack, int defense, int speed) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = maxHp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.statusEffects = new ArrayList<>();
        this.passiveAbilities = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getAttack() {
        int bonus = 0;
        for (StatusEffect effect : statusEffects) {
            bonus += effect.getAttackModifier();
        }
        return attack + bonus;
    }

    public int getBaseAttack() {
        return attack;
    }

    public int getDefense() {
        int bonus = 0;
        for (StatusEffect effect : statusEffects) {
            bonus += effect.getDefenseModifier();
        }
        return defense + bonus;
    }

    public int getBaseDefense() {
        return defense;
    }

    public int getSpeed() {
        int bonus = 0;
        for (StatusEffect effect : statusEffects) {
            bonus += effect.getSpeedModifier();
        }
        return speed + bonus;
    }

    public boolean isAlive() {
        return currentHp > 0;
    }

    public void takeDamage(int amount) {
        currentHp = Math.max(0, currentHp - Math.max(0, amount));
    }

    public void heal(int amount) {
        currentHp = Math.min(maxHp, currentHp + Math.max(0, amount));
    }

    public void increaseAttack(int amount) {
        attack += Math.max(0, amount);
    }

    public void addStatusEffect(StatusEffect effect) {
        if (effect != null) {
            statusEffects.add(effect);
        }
    }

    public List<StatusEffect> getStatusEffects() {
        return statusEffects;
    }

    public boolean canAct() {
        if (!isAlive()) return false;
        for (StatusEffect effect : statusEffects) {
            if (effect.preventsAction()) return false;
        }
        return true;
    }

    public void onTurnStart(BattleContext context) {
        for (StatusEffect effect : statusEffects) {
            effect.onTurnStart(this, context);
        }
    }

    public void onTurnEnd(BattleContext context) {
        for (StatusEffect effect : statusEffects) {
            effect.onTurnEnd(this, context);
        }
        removeExpiredEffects();
    }

    public void onRoundEnd(BattleContext context) {
        for (StatusEffect effect : statusEffects) {
            effect.onRoundEnd(this, context);
        }
        removeExpiredEffects();
    }

    private void removeExpiredEffects() {
        Iterator<StatusEffect> iterator = statusEffects.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().isExpired()) {
                iterator.remove();
            }
        }
    }

    public void addPassiveAbility(PassiveAbility passiveAbility) {
        if (passiveAbility != null) {
            passiveAbilities.add(passiveAbility);
        }
    }
    
    public List<PassiveAbility> getPassiveAbilities() {
        return passiveAbilities;
    }
    
    public void triggerPassiveTurnStart(BattleContext context) {
        for (PassiveAbility passive : passiveAbilities) {
            passive.onTurnStart(this, context);
        }
    }
    
    public void triggerPassiveTurnEnd(BattleContext context) {
        for (PassiveAbility passive : passiveAbilities) {
            passive.onTurnEnd(this, context);
        }
    }
    
    public void triggerPassiveSkillUsed(BattleContext context) {
        for (PassiveAbility passive : passiveAbilities) {
            passive.onSkillUsed(this, context);
        }
    }

}
