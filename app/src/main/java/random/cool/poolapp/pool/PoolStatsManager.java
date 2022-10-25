package random.cool.poolapp.pool;

import android.content.Context;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class PoolStatsManager {
    private PoolerList _poolers = new PoolerList();
    private static PoolStatsManager instance = null;
    public boolean dataReady = false;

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
            int totalPoints = poolerData.getGoals() + poolerData.getAssists();
            totalPoints += poolerData.getGoalieWins() * 3 + poolerData.getGoalieShutouts() * 2;
            poolerData.setTotalPoolPoints(totalPoints);
        }
        Collections.sort(_poolers, new Comparator<PoolerData>(){
            public int compare(PoolerData o1, PoolerData o2)
            {
                return o2.getTotalPoolPoints() - o1.getTotalPoolPoints();
            }
        });
        _poolers.get(PoolerIds.HUGO_DESHAIES).debugInfo();
        dataReady = true;
    }

    public PoolerList getPoolers() {
        return _poolers;
    }
}
