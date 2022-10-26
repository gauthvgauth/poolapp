package random.cool.poolapp.pool.players;

import random.cool.poolapp.pool.players.stats.GoalieStats;

public class Goalie {
    String _name;
    int _id;
    GoalieStats _stats;

    public Goalie(String name, int id) {
        _name = name;
        _id = id;
    }

    public String getName() {
        return _name;
    }

    public int getId() {
        return _id;
    }

    public GoalieStats getStats() {
        return _stats;
    }

    public void setStats(GoalieStats stats) {
        this._stats = stats;
    }
}
