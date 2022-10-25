package random.cool.poolapp;

import android.content.Context;
import android.util.Log;

import java.util.HashMap;

public class PoolStatsManager {
    private HashMap<Poolers, PoolerData> _poolersMap;

    PoolStatsManager(Context context) {
        _poolersMap = new HashMap<>();
        for(Poolers poolerId : Poolers.values()) {
            _poolersMap.put(poolerId, new PoolerData(context, poolerId));
        }
    }

    public void printStatsFor(Poolers poolerId) {
        PoolerData pooler = _poolersMap.get(poolerId);
        while(!pooler.isDataReady()) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        for (String playerName : pooler.getOffense().keySet()) {
            PlayerStats stats = pooler.getStatsForPlayer(playerName);
            Log.d("VINCENT", playerName + " has " + stats.getGoals() + " goals, " +
                    stats.getAssists() + " assists in " + stats.getGamesPlayed() + " games.");
        }
        for (String playerName : pooler.getDefense().keySet()) {
            PlayerStats stats = pooler.getStatsForPlayer(playerName);
            Log.d("VINCENT", playerName + " has " + stats.getGoals() + " goals, " +
                    stats.getAssists() + " assists in " + stats.getGamesPlayed() + " games.");
        }
        for (String playerName : pooler.getGoalies().keySet()) {
            GoalieStats stats = pooler.getStatsForGoalie(playerName);
            Log.d("VINCENT", playerName + " has " + stats.getWins() + " wins, " +
                    stats.getShutouts() + " shutouts in " + stats.getGamesPlayed() + " games.");
        }
    }
}
