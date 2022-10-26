package random.cool.poolapp.pool.players.stats;

public class PlayerStats {
    private int _assists;
    private int _goals;
    private int _gamesPlayed;
    private int _hatTricks;

    public PlayerStats(int assists, int goals, int gamesPlayed, int hatTricks) {
        _assists = assists;
        _goals = goals;
        _gamesPlayed = gamesPlayed;
        _hatTricks = hatTricks;
    }

    public int getAssists() {
        return _assists;
    }

    public int getGoals() {
        return _goals;
    }

    public int getGamesPlayed() {
        return _gamesPlayed;
    }

    public int getHatTricks() {
        return _hatTricks;
    }

    public int getPoints() {
        return _assists + _goals;
    }
}
