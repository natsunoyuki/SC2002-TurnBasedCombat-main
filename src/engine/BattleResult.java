package engine;

public class BattleResult {
    private final boolean playerWon;
    private final int totalRounds;
    private final int remainingHp;
    private final int enemiesRemaining;
    private final String playerName;
    private final int finalAttack;

    public BattleResult(boolean playerWon, int totalRounds, int remainingHp,
                        int enemiesRemaining, String playerName, int finalAttack) {
        this.playerWon = playerWon;
        this.totalRounds = totalRounds;
        this.remainingHp = remainingHp;
        this.enemiesRemaining = enemiesRemaining;
        this.playerName = playerName;
        this.finalAttack = finalAttack;
    }

    public boolean isPlayerWon() {
        return playerWon;
    }

    public int getTotalRounds() {
        return totalRounds;
    }

    public int getRemainingHp() {
        return remainingHp;
    }

    public int getEnemiesRemaining() {
        return enemiesRemaining;
    }

    public String getPlayerName() {
        return playerName;
    }

    public int getFinalAttack() {
        return finalAttack;
    }
}