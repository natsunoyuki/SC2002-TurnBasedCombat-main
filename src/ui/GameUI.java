package ui;

import combatants.Combatant;
import combatants.Player;
import engine.BattleContext;
import engine.BattleResult;
import engine.Difficulty;
import items.Item;

import java.util.List;

public interface GameUI {
    Player choosePlayer();
    List<Item> chooseStartingItems();
    Difficulty chooseDifficulty();
    PlayerTurnChoice choosePlayerTurn(Player player, BattleContext context);

    void showRoundHeader(int roundNumber);
    void showTurnMessage(String message);
    void showRoundSummary(BattleContext context);
    void showBackupSpawn(BattleContext context);
    void showBattleResult(BattleResult result);
    void showMessage(String message);

    Combatant chooseTarget(List<? extends Combatant> targets, String prompt);

    int choosePostBattleOption();
}