package random.cool.poolapp.pool.stats;

public class PlayerStats {
    private int _assists;
    private int _goals;
    private int _gamesPlayed;
    private int _hatTricks;
    private PlayerPosition _position;

    public PlayerStats(int assists, int goals, int gamesPlayed, int hatTricks, PlayerPosition position) {
        _assists = assists;
        _goals = goals;
        _gamesPlayed = gamesPlayed;
        _position = position;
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

    public PlayerPosition getPosition() { return _position;}
}
