package random.cool.poolapp.pool;

import android.content.Context;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import random.cool.poolapp.pool.players.Goalie;
import random.cool.poolapp.pool.players.Player;
import random.cool.poolapp.pool.players.stats.GoalieStats;
import random.cool.poolapp.pool.players.stats.PlayerStats;

public class PoolStatsManager {
    private PoolerList _poolers = new PoolerList();
    private static PoolStatsManager instance = null;
    public boolean dataReady = false;
    private final int GOALIE_WINS_MODIFIER = 3;
    private final int GOALIE_SHUTOUT_MODIFIER = 2;
    private final int GOAL_MODIFIER = 1;
    private final int ASSISTS_MODIFIER = 1;
    private final int HAT_TRICK_MODIFIER = 2;

    public static PoolStatsManager getInstance() {
        if (instance == null) {
            instance = new PoolStatsManager();
        }
        return instance;
    }

    private PoolStatsManager() {}

    public void loadInitialData(Context context) {
        for(PoolerIds poolerId : PoolerIds.values()) {
            _poolers.add(new PoolerData(context, poolerId));
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                sortPoolers();
            }
        }).start();
    }

    private boolean areAllPoolersReady() {
        for (PoolerData poolerData: _poolers) {
            if (!poolerData.isDataReady()) {
                return false;
            }
        }
        return true;
    }

    private void sortPoolers() {
        while(!areAllPoolersReady()) { // TODO: this is awful
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        for (PoolerData poolerData: _poolers) {
            int totalPoints = poolerData.getGoals() + poolerData.getAssists() + poolerData.getTotalHatTricks() * 2;
            totalPoints += poolerData.getGoalieWins() * 3 + poolerData.getGoalieShutouts() * 2;
            poolerData.setTotalPoolPoints(totalPoints);
        }
        Collections.sort(_poolers, new Comparator<PoolerData>(){
            public int compare(PoolerData o1, PoolerData o2)
            {
                return o2.getTotalPoolPoints() - o1.getTotalPoolPoints();
            }
        });
        dataReady = true;
    }

    public PoolerList getPoolers() {
        return _poolers;
    }

    public int calculatePoolPoints(PlayerStats stats) {
        return stats.getGoals() * GOAL_MODIFIER + stats.getAssists() * ASSISTS_MODIFIER + stats.getHatTricks() * HAT_TRICK_MODIFIER;
    }

    public int calculatePoolPoints(GoalieStats stats) {
        return stats.getWins() * GOALIE_WINS_MODIFIER + stats.getShutouts() * GOALIE_SHUTOUT_MODIFIER;
    }

    public ArrayList<Player> getSortedPlayersList(PoolerIds id) {
        PoolerData pooler = _poolers.get(id);
        ArrayList<Player> toReturn = pooler.getPlayers();

        Collections.sort(toReturn, new Comparator<Player>(){
            public int compare(Player o1, Player o2)
            {
                return calculatePoolPoints(o2.getStats()) - calculatePoolPoints(o1.getStats());
            }
        });

        return toReturn;
    }

    public ArrayList<Goalie> getSortedGoaliesList(PoolerIds id) {
        PoolerData pooler = _poolers.get(id);
        ArrayList<Goalie> toReturn = pooler.getGoalies();

        Collections.sort(toReturn, new Comparator<Goalie>(){
            public int compare(Goalie o1, Goalie o2)
            {
                return calculatePoolPoints(o2.getStats()) - calculatePoolPoints(o1.getStats());
            }
        });

        return toReturn;
    }
}
