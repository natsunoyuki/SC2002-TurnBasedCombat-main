package engine;

import actions.Action;
import actions.UseItemAction;
import actions.UseSkillAction;
import combatants.Combatant;
import combatants.Enemy;
import combatants.Player;
import effects.StatusEffect;
import items.PowerStone;
import strategy.TurnOrderStrategy;
import ui.GameUI;
import ui.PlayerTurnChoice;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class BattleEngine {
    private final BattleContext context;
    private final TurnOrderStrategy turnOrderStrategy;
    private final GameUI ui;

    public BattleEngine(BattleContext context, TurnOrderStrategy turnOrderStrategy, GameUI ui) {
        this.context = context;
        this.turnOrderStrategy = turnOrderStrategy;
        this.ui = ui;
    }

    public BattleResult startBattle() {
        while (!context.isBattleOver()) {
            runRound();

            if (!context.isBattleOver() && context.shouldSpawnBackup()) {
                context.spawnBackupWave();
                ui.showBackupSpawn(context);
            }

            if (!context.isBattleOver()) {
                context.nextRound();
            }
        }

        Player player = context.getPlayer();

        BattleResult result = new BattleResult(
                player.isAlive(),
                context.getRoundNumber(),
                player.getCurrentHp(),
                context.getAliveEnemies().size(),
                player.getName(),
                player.getAttack()
        );

        ui.showBattleResult(result);
        return result;
    }

    private void runRound() {
        ui.showRoundHeader(context.getRoundNumber());

        List<Combatant> turnList = new ArrayList<>();
        if (context.getPlayer().isAlive()) {
            turnList.add(context.getPlayer());
        }
        turnList.addAll(context.getAliveEnemies());

        List<Combatant> ordered = turnOrderStrategy.determineOrder(turnList);
        ui.showMessage("Turn Order: " + formatTurnOrder(ordered));

        for (Combatant actor : ordered) {
            if (context.isBattleOver()) break;
            if (!actor.isAlive()) continue;

            actor.onTurnStart(context);
            actor.triggerPassiveTurnStart(context);
            
            if (!actor.canAct()) {
                ui.showTurnMessage(actor.getName() + " cannot act.");
                actor.triggerPassiveTurnEnd(context);
                actor.onTurnEnd(context);
                continue;
            }

            if (actor instanceof Player player) {
                handlePlayerTurn(player);
            } else if (actor instanceof Enemy enemy) {
                handleEnemyTurn(enemy);
            }

            actor.triggerPassiveTurnEnd(context);
            actor.onTurnEnd(context);
        }

        processRoundEndWithExpiryMessages(context.getPlayer());
        for (Enemy enemy : context.getEnemies()) {
            processRoundEndWithExpiryMessages(enemy);
        }

        ui.showRoundSummary(context);
    }

    private void handlePlayerTurn(Player player) {
        PlayerTurnChoice choice = ui.choosePlayerTurn(player, context);
        Action action = choice.getAction();
        Combatant target = choice.getTarget();

        int beforePlayerHp = player.getCurrentHp();
        Map<Enemy, Integer> enemyHpBefore = captureEnemyHp();

        int cooldownBeforeTurn = player.getSkillCooldownRemaining();
        boolean usedDirectSkill = action instanceof UseSkillAction;
        boolean usedPowerStone = action instanceof UseItemAction
                && choice.getItem() instanceof PowerStone;

        action.execute(player, target, context);
        if (usedDirectSkill) {
            player.triggerPassiveSkillUsed(context);
        }

        String actionLabel = resolvePlayerActionLabel(choice, player);

        if (target != null) {
            int beforeTargetHp = enemyHpBefore.getOrDefault(target, target.getCurrentHp());
            ui.showTurnMessage(player.getName() + " uses " + actionLabel +
                    " on " + target.getName() +
                    " | HP: " + beforeTargetHp + " -> " + target.getCurrentHp());
        } else {
            ui.showTurnMessage(player.getName() + " uses " + actionLabel);

            boolean anyEnemyChanged = showEnemyHpChanges(enemyHpBefore);

            if (!anyEnemyChanged) {
                ui.showTurnMessage(player.getName() + " | HP: " +
                        beforePlayerHp + " -> " + player.getCurrentHp());
            }
        }

        // Cooldown goes down only after a completed turn,
        // and Power Stone must not change cooldown.
        if (cooldownBeforeTurn > 0 && !usedDirectSkill && !usedPowerStone) {
            player.reduceCooldownAtTurnStart();
        }
    }

    private void handleEnemyTurn(Enemy enemy) {
        Action action = enemy.getActionStrategy().chooseAction(enemy, context);
        Player player = context.getPlayer();

        int before = player.getCurrentHp();
        boolean smokeBombActive = hasEffect(player, "Smoke Bomb Invulnerability");

        action.execute(enemy, player, context);
        int after = player.getCurrentHp();

        if (smokeBombActive && before == after) {
            ui.showTurnMessage(enemy.getName() + " uses " + action.getName() +
                    " on " + player.getName() +
                    " | 0 damage (Smoke Bomb active) | " +
                    player.getName() + " HP: " + after);
        } else {
            ui.showTurnMessage(enemy.getName() + " uses " + action.getName() +
                    " on " + player.getName() +
                    " | HP: " + before + " -> " + after);
        }
    }

    private void processRoundEndWithExpiryMessages(Combatant combatant) {
        Map<String, Integer> before = captureEffectCounts(combatant);
        combatant.onRoundEnd(context);
        Map<String, Integer> after = captureEffectCounts(combatant);

        for (String expiredEffect : getExpiredEffectNames(before, after)) {
            ui.showTurnMessage(combatant.getName() + " | " + expiredEffect + " expires");
        }
    }

    private String formatTurnOrder(List<Combatant> ordered) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ordered.size(); i++) {
            Combatant combatant = ordered.get(i);
            sb.append(combatant.getName())
              .append(" (SPD ")
              .append(combatant.getSpeed())
              .append(")");
            if (i < ordered.size() - 1) {
                sb.append(" -> ");
            }
        }
        return sb.toString();
    }

    private String resolvePlayerActionLabel(PlayerTurnChoice choice, Player player) {
        Action action = choice.getAction();

        if (action instanceof UseSkillAction) {
            return player.getSpecialSkill().getName();
        }

        if (action instanceof UseItemAction && choice.getItem() != null) {
            return choice.getItem().getName();
        }

        return action.getName();
    }

    private Map<Enemy, Integer> captureEnemyHp() {
        Map<Enemy, Integer> enemyHp = new LinkedHashMap<>();
        for (Enemy enemy : context.getEnemies()) {
            enemyHp.put(enemy, enemy.getCurrentHp());
        }
        return enemyHp;
    }

    private boolean showEnemyHpChanges(Map<Enemy, Integer> enemyHpBefore) {
        boolean changed = false;

        for (Enemy enemy : context.getEnemies()) {
            int before = enemyHpBefore.getOrDefault(enemy, enemy.getCurrentHp());
            int after = enemy.getCurrentHp();

            if (before != after) {
                ui.showTurnMessage(enemy.getName() + " | HP: " + before + " -> " + after);
                changed = true;
            }
        }

        return changed;
    }

    private boolean hasEffect(Combatant combatant, String effectName) {
        for (StatusEffect effect : combatant.getStatusEffects()) {
            if (effect.getName().equals(effectName)) {
                return true;
            }
        }
        return false;
    }

    private Map<String, Integer> captureEffectCounts(Combatant combatant) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (StatusEffect effect : combatant.getStatusEffects()) {
            counts.put(effect.getName(), counts.getOrDefault(effect.getName(), 0) + 1);
        }
        return counts;
    }

    private List<String> getExpiredEffectNames(Map<String, Integer> before, Map<String, Integer> after) {
        List<String> expired = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : before.entrySet()) {
            String effectName = entry.getKey();
            int beforeCount = entry.getValue();
            int afterCount = after.getOrDefault(effectName, 0);

            for (int i = 0; i < beforeCount - afterCount; i++) {
                expired.add(effectName);
            }
        }

        return expired;
    }
}
