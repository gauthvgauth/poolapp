package random.cool.poolapp;

public class GoalieStats {
    private int _wins = 0;
    private int _shutouts = 0;
    private int _gamesPlayed = 0;

    GoalieStats(int wins, int shutouts, int gamesPlayed) {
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
