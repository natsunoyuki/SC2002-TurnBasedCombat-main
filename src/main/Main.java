package main;

import combatants.Player;
import combatants.Warrior;
import combatants.Wizard;
import engine.BattleContext;
import engine.BattleEngine;
import engine.Difficulty;
import engine.LevelConfig;
import engine.LevelFactory;
import items.Item;
import items.Potion;
import items.PowerStone;
import items.SmokeBomb;
import strategy.SpeedTurnOrderStrategy;
import ui.ConsoleUI;
import ui.GameUI;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        GameUI ui = new ConsoleUI();
        LevelFactory factory = new LevelFactory();

        boolean running = true;
        boolean replaySameSettings = false;

        String savedPlayerType = null;
        List<String> savedItemNames = new ArrayList<>();
        Difficulty savedDifficulty = null;

        while (running) {
            Player player;
            List<Item> items;
            Difficulty difficulty;

            if (replaySameSettings && savedPlayerType != null && savedDifficulty != null) {
                ui.showMessage("\nReplaying with same settings...\n");
                player = createPlayer(savedPlayerType);
                items = createItems(savedItemNames);
                difficulty = savedDifficulty;
            } else {
                player = ui.choosePlayer();
                items = ui.chooseStartingItems();
                difficulty = ui.chooseDifficulty();

                savedPlayerType = player.getName();
                savedItemNames = extractItemNames(items);
                savedDifficulty = difficulty;
            }

            for (Item item : items) {
                player.getInventory().addItem(item);
            }

            LevelConfig levelConfig = factory.createLevel(difficulty);

            BattleContext context = new BattleContext(
                    player,
                    levelConfig.getInitialEnemies(),
                    levelConfig.getBackupEnemies()
            );

            BattleEngine engine = new BattleEngine(
                    context,
                    new SpeedTurnOrderStrategy(),
                    ui
            );

            engine.startBattle();

            int choice = ui.choosePostBattleOption();

            switch (choice) {
                case 1 -> replaySameSettings = true;
                case 2 -> replaySameSettings = false;
                case 3 -> {
                    running = false;
                    ui.showMessage("Thanks for playing!");
                }
            }
        }
    }

    private static Player createPlayer(String playerType) {
        if ("Warrior".equals(playerType)) {
            return new Warrior();
        }
        return new Wizard();
    }

    private static List<String> extractItemNames(List<Item> items) {
        List<String> itemNames = new ArrayList<>();
        for (Item item : items) {
            itemNames.add(item.getName());
        }
        return itemNames;
    }

    private static List<Item> createItems(List<String> itemNames) {
        List<Item> items = new ArrayList<>();
        for (String name : itemNames) {
            switch (name) {
                case "Potion" -> items.add(new Potion());
                case "Power Stone" -> items.add(new PowerStone());
                case "Smoke Bomb" -> items.add(new SmokeBomb());
            }
        }
        return items;
    }
}