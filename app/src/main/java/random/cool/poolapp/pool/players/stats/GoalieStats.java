package random.cool.poolapp.pool.players.stats;

public class GoalieStats {
    private int _wins;
    private int _shutouts;
    private int _gamesPlayed;

    public GoalieStats(int wins, int shutouts, int gamesPlayed) {
        _wins = wins;
        _shutouts = shutouts;
        _gamesPlayed = gamesPlayed;
    }

    public int getWins() {
        return _wins;
    }

    public int getShutouts() {
        return _shutouts;
    }

    public int getGamesPlayed() {
        return _gamesPlayed;
    }
}
