package random.cool.poolapp;

public class PlayerStats {
    private int _assists = 0;
    private int _goals = 0;
    private int _gamesPlayed = 0;

    PlayerStats(int assists, int goals, int gamesPlayed) {
        _assists = assists;
        _goals = goals;
        _gamesPlayed = gamesPlayed;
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

    public int getPoints() {
        return _assists + _goals;
    }
}
