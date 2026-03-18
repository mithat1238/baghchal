package be.kdg.baghchal.Database;

/**
 * Immutable data class that holds one row from the leaderboard query.
 * Every field maps directly to a column in the leaderboard view.
 */
public class LeaderboardEntry {

    private final int    rank;
    private final String playerName;
    private final int    gamesPlayed;
    private final int    wins;
    private final int    losses;
    private final double winPercentage;       // 0-100
    private final int    totalPlayTimeSeconds;
    private final double avgMovesPerGame;
    private final double avgSecondsPerMove;

    public LeaderboardEntry(int rank, String playerName, int gamesPlayed,
                            int wins, int losses, double winPercentage,
                            int totalPlayTimeSeconds,
                            double avgMovesPerGame, double avgSecondsPerMove) {
        this.rank                 = rank;
        this.playerName           = playerName;
        this.gamesPlayed          = gamesPlayed;
        this.wins                 = wins;
        this.losses               = losses;
        this.winPercentage        = winPercentage;
        this.totalPlayTimeSeconds = totalPlayTimeSeconds;
        this.avgMovesPerGame      = avgMovesPerGame;
        this.avgSecondsPerMove    = avgSecondsPerMove;
    }

    // ── Getters ───────────────────────────────────────────────────────────────
    public int    getRank()                 { return rank; }
    public String getPlayerName()           { return playerName; }
    public int    getGamesPlayed()          { return gamesPlayed; }
    public int    getWins()                 { return wins; }
    public int    getLosses()               { return losses; }
    public double getWinPercentage()        { return winPercentage; }
    public int    getTotalPlayTimeSeconds() { return totalPlayTimeSeconds; }
    public double getAvgMovesPerGame()      { return avgMovesPerGame; }
    public double getAvgSecondsPerMove()    { return avgSecondsPerMove; }

    /** Returns total play time formatted as HH:MM:SS. */
    public String getFormattedPlayTime() {
        int h = totalPlayTimeSeconds / 3600;
        int m = (totalPlayTimeSeconds % 3600) / 60;
        int s = totalPlayTimeSeconds % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
}