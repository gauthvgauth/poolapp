package random.cool.poolapp.pool.players;

import random.cool.poolapp.pool.players.stats.PlayerStats;

public class Player {
    String _name;
    int _id;
    PlayerStats _stats;
    PlayerPosition _position;

    public Player(String name, int id, PlayerPosition position) {
        _name = name;
        _id = id;
        _position = position;
    }

    public String getName() {
        return _name;
    }

    public int getId() {
        return _id;
    }

    public PlayerPosition getPosition() {
        return _position;
    }

    public PlayerStats getStats() {
        return _stats;
    }

    public void setStats(PlayerStats stats) {
        this._stats = stats;
    }
}
