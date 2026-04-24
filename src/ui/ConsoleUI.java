package ui;

import actions.BasicAttackAction;
import actions.DefendAction;
import actions.UseItemAction;
import actions.UseSkillAction;
import combatants.Combatant;
import combatants.Player;
import combatants.Warrior;
import combatants.Wizard;
import effects.StatusEffect;
import engine.BattleContext;
import engine.BattleResult;
import engine.Difficulty;
import items.Item;
import items.Potion;
import items.PowerStone;
import items.SmokeBomb;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI implements GameUI {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public Player choosePlayer() {
        while (true) {
            System.out.println("===== Turn-Based Combat Arena =====");
            System.out.println("Choose Player:");
            System.out.println("1. Warrior | HP: 260 | ATK: 40 | DEF: 20 | SPD: 30");
            System.out.println("   Skill: Shield Bash - Deal BasicAttack damage to one enemy and stun it for this turn and next turn.");
            System.out.println("2. Wizard  | HP: 200 | ATK: 50 | DEF: 10 | SPD: 20");
            System.out.println("   Skill: Arcane Blast - Deal BasicAttack damage to all enemies. Each kill gives +10 ATK until end of level.");
            System.out.print("Enter choice: ");
            int choice = readInt();

            if (choice == 1) return new Warrior();
            if (choice == 2) return new Wizard();

            System.out.println("Invalid choice. Try again.");
        }
    }

    @Override
    public List<Item> chooseStartingItems() {
        List<Item> items = new ArrayList<>();

        System.out.println("\nChoose 2 starting items (duplicates allowed):");
        System.out.println("1. Potion");
        System.out.println("2. Power Stone");
        System.out.println("3. Smoke Bomb");

        for (int i = 1; i <= 2; i++) {
            while (true) {
                System.out.print("Choose item " + i + ": ");
                int choice = readInt();

                if (choice == 1) {
                    items.add(new Potion());
                    break;
                } else if (choice == 2) {
                    items.add(new PowerStone());
                    break;
                } else if (choice == 3) {
                    items.add(new SmokeBomb());
                    break;
                } else {
                    System.out.println("Invalid choice. Try again.");
                }
            }
        }

        return items;
    }

    @Override
    public Difficulty chooseDifficulty() {
        while (true) {
            System.out.println("\nChoose Difficulty:");
            System.out.println("1. Easy   | Initial Spawn: 3 Goblins");
            System.out.println("2. Medium | Initial Spawn: 1 Goblin, 1 Wolf | Backup Spawn: 2 Wolves");
            System.out.println("3. Hard   | Initial Spawn: 2 Goblins | Backup Spawn: 1 Goblin, 2 Wolves");

            System.out.println("\nEnemy Attributes:");
            System.out.println("Goblin | HP: 55 | ATK: 35 | DEF: 15 | SPD: 25");
            System.out.println("Wolf   | HP: 40 | ATK: 45 | DEF: 5  | SPD: 35");

            System.out.print("Enter choice: ");
            int choice = readInt();

            if (choice == 1) return Difficulty.EASY;
            if (choice == 2) return Difficulty.MEDIUM;
            if (choice == 3) return Difficulty.HARD;

            System.out.println("Invalid choice. Try again.");
        }
    }

    @Override
    public PlayerTurnChoice choosePlayerTurn(Player player, BattleContext context) {
        while (true) {
            System.out.println("\nYour turn: " + player.getName());
            System.out.println("HP: " + player.getCurrentHp() + "/" + player.getMaxHp());
            System.out.println("Skill: " + player.getSpecialSkill().getName() +
                    " | Cooldown remaining: " + player.getSkillCooldownRemaining());

            System.out.println("Actions:");
            System.out.println("1. Basic Attack");
            System.out.println("2. Defend");
            System.out.println("3. Use Item");
            System.out.println("4. Use Skill");
            System.out.print("Enter choice: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> {
                    Combatant target = chooseTarget(context.getAliveEnemies(), "Choose enemy target:");
                    return new PlayerTurnChoice(new BasicAttackAction(), target, null);
                }
                case 2 -> {
                    return new PlayerTurnChoice(new DefendAction(), null, null);
                }
                case 3 -> {
                    List<Item> available = player.getInventory().getAvailableItems();
                    if (available.isEmpty()) {
                        System.out.println("No available items.");
                        continue;
                    }

                    Item item = chooseItem(available);

                    Combatant target = null;
                    if (item instanceof PowerStone && player.getSpecialSkill().requiresTarget()) {
                        target = chooseTarget(context.getAliveEnemies(), "Choose enemy target:");
                    }

                    return new PlayerTurnChoice(new UseItemAction(item), target, item);
                }
                case 4 -> {
                    if (!player.isSkillReady()) {
                        System.out.println("Skill is on cooldown.");
                        continue;
                    }

                    Combatant target = null;
                    if (player.getSpecialSkill().requiresTarget()) {
                        target = chooseTarget(context.getAliveEnemies(), "Choose enemy target:");
                    }

                    return new PlayerTurnChoice(new UseSkillAction(), target, null);
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private Item chooseItem(List<Item> items) {
        while (true) {
            System.out.println("Choose item:");
            for (int i = 0; i < items.size(); i++) {
                System.out.println((i + 1) + ". " + items.get(i).getName());
            }
            System.out.print("Enter choice: ");
            int choice = readInt();

            if (choice >= 1 && choice <= items.size()) {
                return items.get(choice - 1);
            }

            System.out.println("Invalid choice. Try again.");
        }
    }

    @Override
    public Combatant chooseTarget(List<? extends Combatant> targets, String prompt) {
        while (true) {
            System.out.println(prompt);
            for (int i = 0; i < targets.size(); i++) {
                Combatant target = targets.get(i);
                System.out.println((i + 1) + ". " + target.getName()
                        + " (HP: " + target.getCurrentHp() + "/" + target.getMaxHp() + ")");
            }
            System.out.print("Enter choice: ");
            int choice = readInt();

            if (choice >= 1 && choice <= targets.size()) {
                return targets.get(choice - 1);
            }

            System.out.println("Invalid choice. Try again.");
        }
    }

    @Override
    public void showRoundHeader(int roundNumber) {
        System.out.println("\n====================");
        System.out.println("Round " + roundNumber);
        System.out.println("====================");
    }

    @Override
    public void showTurnMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showRoundSummary(BattleContext context) {
        Player player = context.getPlayer();

        System.out.println("\n--- Round Summary ---");
        System.out.println(player.getName() + " | HP: " +
                player.getCurrentHp() + "/" + player.getMaxHp() +
                " | Status: " + (player.isAlive() ? "ALIVE" : "ELIMINATED"));

        if ("Wizard".equals(player.getName())) {
            System.out.println("Wizard ATK: " + player.getAttack());
        }

        System.out.println("Cooldown Remaining: " + player.getSkillCooldownRemaining());
        System.out.println("Active Effects: " + formatEffects(player));
        System.out.println("Items: " + formatItemCounts(player));

        for (Combatant enemy : context.getEnemies()) {
            System.out.println(enemy.getName() + " | HP: " +
                    enemy.getCurrentHp() + "/" + enemy.getMaxHp() +
                    " | Status: " + (enemy.isAlive() ? "ALIVE" : "ELIMINATED") +
                    " | Effects: " + formatEffects(enemy));
        }
    }

    @Override
    public void showBackupSpawn(BattleContext context) {
        System.out.println("\nBackup enemies have spawned!");
        for (Combatant enemy : context.getAliveEnemies()) {
            System.out.println(enemy.getName() + " enters battle with HP " + enemy.getCurrentHp());
        }
    }

    @Override
    public void showBattleResult(BattleResult result) {
        System.out.println("\n===== Game Completion =====");
        if (result.isPlayerWon()) {
            System.out.println("Congratulations, you have defeated all your enemies.");
            System.out.println("Statistics: Remaining HP: " + result.getRemainingHp() +
                    " | Total Rounds: " + result.getTotalRounds());

            if ("Wizard".equals(result.getPlayerName())) {
                System.out.println("Final Wizard ATK: " + result.getFinalAttack());
            }
        } else {
            System.out.println("Defeated. Don't give up, try again!");
            System.out.println("Statistics: Enemies remaining: " + result.getEnemiesRemaining() +
                    " | Total Rounds Survived: " + result.getTotalRounds());
        }
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public int choosePostBattleOption() {
        while (true) {
            System.out.println("\nChoose next action:");
            System.out.println("1. Replay with same settings");
            System.out.println("2. Start a new game");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt();
            if (choice >= 1 && choice <= 3) {
                return choice;
            }

            System.out.println("Invalid choice. Try again.");
        }
    }

    private String formatEffects(Combatant combatant) {
        if (combatant.getStatusEffects().isEmpty()) {
            return "None";
        }
    
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < combatant.getStatusEffects().size(); i++) {
            StatusEffect effect = combatant.getStatusEffects().get(i);
    
            sb.append(effect.getName());
    
            if (!effect.isPermanent()) {
                sb.append("(").append(effect.getRemainingTurns()).append(")");
            }
    
            if (i < combatant.getStatusEffects().size() - 1) {
                sb.append(", ");
            }
        }
        return sb.toString();
    }

    private String formatItemCounts(Player player) {
        return "Power Stone: " + countRemainingItem(player, "Power Stone") +
                " | Potion: " + countRemainingItem(player, "Potion") +
                " | Smoke Bomb: " + countRemainingItem(player, "Smoke Bomb");
    }

    private int countRemainingItem(Player player, String itemName) {
        int count = 0;
        for (Item item : player.getInventory().getItems()) {
            if (item.getName().equals(itemName) && !item.isConsumed()) {
                count++;
            }
        }
        return count;
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Please enter a number: ");
        }
        return scanner.nextInt();
    }
}
