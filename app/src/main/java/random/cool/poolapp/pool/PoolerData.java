package random.cool.poolapp.pool;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Locale;

import random.cool.poolapp.pool.stats.GoalieStats;
import random.cool.poolapp.pool.stats.PlayerPosition;
import random.cool.poolapp.pool.stats.PlayerStats;
import random.cool.poolapp.utils.FileUtils;

public class PoolerData {
    private PoolerIds _id;
    private Context _context;
    private static final String TAG = PoolerData.class.getName();
    private boolean _dataReady = false;
    // TODO: there should not be 4 hashmaps
    private HashMap<Integer, String> _players  = new HashMap<>();
    private HashMap<Integer, String> _goalies  = new HashMap<>();
    private HashMap<Integer, PlayerStats> _playerStats  = new HashMap<>();
    private HashMap<Integer, GoalieStats> _goalieStats  = new HashMap<>();
    private int _totalPoolPoints = 0;

    // TODO: Get from the game endpoint
    // TODO: Save everything to a file

    PoolerData(Context context, PoolerIds id) {
        _context = context;
        _id = id;
        loadDataFromJSON();
        updateStats();
    }

    private void loadDataFromJSON() {
        String fileName = PoolerHelper.getPoolerDataFileName(_id);
        try {
            JSONObject obj = new JSONObject(FileUtils.loadFromAssets(_context, fileName)); // TODO: fix warning
            int id = obj.getInt("id");
            String name = obj.getString("name");
            JSONArray offense = obj.getJSONArray("offense");
            JSONArray defense = obj.getJSONArray("defense");
            JSONArray goalies = obj.getJSONArray("goalies");

            Log.d(TAG, name + " " + id);
            assert(offense.length() == 10);
            for (int i = 0; i < offense.length(); i++) {
                JSONObject inside = offense.getJSONObject(i);
                String playerName = inside.getString("name");
                int playerId = inside.getInt("id");
                _players.put(playerId, playerName);
            }
            assert (defense.length() == 5);
            for (int i = 0; i < defense.length(); i++) {
                JSONObject inside = defense.getJSONObject(i);
                String playerName = inside.getString("name");
                int playerId = inside.getInt("id");
                _players.put(playerId, playerName);
            }
            assert (goalies.length() == 2);
            for (int i = 0; i < goalies.length(); i++) {
                JSONObject inside = goalies.getJSONObject(i);
                String playerName = inside.getString("name");
                int playerId = inside.getInt("id");
                _goalies.put(playerId, playerName);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void updateStats() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int playerId : _players.keySet()) {
                    PlayerStats stats = NhlApiHandler.getInstance().getPlayerStats(playerId);
                    _playerStats.put(playerId, stats);
                }
                for (int goalieId : _goalies.keySet()) {
                    GoalieStats stats = NhlApiHandler.getInstance().getGoalieStats(goalieId);
                    _goalieStats.put(goalieId, stats);
                }
                _dataReady = true;
                Log.d("vincent", "done updating");
            }
        }).start();
    }

    private JSONObject createJSON() {
        JSONObject out = new JSONObject();
        try {
            out.put("id", _id.ordinal());
            out.put("name", PoolerHelper.getPoolerName(_id));
            JSONArray offense = new JSONArray();
            JSONArray defense = new JSONArray();

            // TODO: fix
//            for(String playerName : _players.values()) {
//                JSONObject player = new JSONObject();
//                player.put("id", _players.get(playerName));
//                player.put("name", playerName);
//
//                if(player.getPo)
//                offense.put(player);
//                defense.put(player);
//            }
//            out.put("offense", offense);
//            out.put("defense", defense);

            JSONArray goalies = new JSONArray();
            for(String playerName : _goalies.values()) {
                JSONObject player = new JSONObject();
                player.put("id", _goalies.get(playerName));
                player.put("name", playerName);
                goalies.put(player);
            }
            out.put("goalies", goalies);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return out;
    }

    public HashMap<Integer, String> getPlayers() {
        return _players;
    }

    public HashMap<Integer, String> getGoalies() {
        return _goalies;
    }

    public boolean isDataReady() {
        return _dataReady;
    }


    public PlayerStats getStatsForPlayer(String playerName) {
        String nameToUse = playerName.toUpperCase(Locale.ROOT);
        if (_players.containsKey(nameToUse)) {
            return _playerStats.get(_players.get(nameToUse));
        }
        return new PlayerStats(0, 0, 0, 0, PlayerPosition.DEFENSE);
    }

    public GoalieStats getStatsForGoalie(String goalieName) {
        String nameToUse = goalieName.toUpperCase(Locale.ROOT);
        return _goalieStats.get(_goalies.get(nameToUse));
    }

    public int getTotalGames() {
        int totalGames = 0;
        for (PlayerStats stats : _playerStats.values()) {
            totalGames += stats.getGamesPlayed();
        }
        for (GoalieStats stats : _goalieStats.values()) {
            totalGames += stats.getGamesPlayed();
        }
        return totalGames;
    }

    public int getGoalieWins() {
        int wins = 0;
        for (GoalieStats stats : _goalieStats.values()) {
            wins += stats.getWins();
        }
        return wins;
    }

    public int getGoalieShutouts() {
        int shutouts = 0;
        for (GoalieStats stats : _goalieStats.values()) {
            shutouts += stats.getShutouts();
        }
        return shutouts;
    }

    public int getGoals() {
        int goals = 0;
        for (PlayerStats stats : _playerStats.values()) {
            goals += stats.getGoals();
        }
        return goals;
    }

    public int getAssists() {
        int assists = 0;
        for (PlayerStats stats : _playerStats.values()) {
            assists += stats.getAssists();
        }
        return assists;
    }

    public int getTotalHatTricks() {
        int hatTricks = 0;
        for (PlayerStats stats : _playerStats.values()) {
            hatTricks += stats.getHatTricks();
        }
        return hatTricks;
    }

    public int getTotalPoolPoints() {
        return _totalPoolPoints;
    }

    public void setTotalPoolPoints(int totalPoolPoints) {
        _totalPoolPoints = totalPoolPoints;
    }

    public PoolerIds getId() {
        return _id;
    }

    public String getName() {
        return PoolerHelper.getPoolerName(_id);
    }

    public void debugInfo() {
        Log.d("Vincent", "Pooler " + PoolerHelper.getPoolerName(_id) + " total pool points: " + _totalPoolPoints);
        Log.d("Vincent", getGoals() + " goals, " + getTotalHatTricks() + " hattricks, " + getAssists() + " assists, ");
        Log.d("Vincent", getGoalieWins() + " wins " + getGoalieShutouts() + " shutouts");
//        for(int id : _playerStats.keySet()) {
//            String printOut = _players.get(id) + "(" + id + ")" + " has ";
//            PlayerStats playerStats = _playerStats.get(id);
//            printOut +=  playerStats.getGoals() + " goals, " + playerStats.getAssists() + " assists, " + playerStats.getPoints() + " points.";
//            printOut += "And " + playerStats.getHatTricks() + " hat tricks in " + playerStats.getGamesPlayed() + " games.";
//            printOut += " In " + playerStats.getGamesPlayed() + " games.";
//            printOut += "\nMeaning a pool point contribution of " + String.valueOf(playerStats.getPoints() + playerStats.getHatTricks()*2);
//
//            Log.d("Vincent", printOut);
//        }
//
//        for(int id : _goalies.keySet()) {
//            String printOut = _goalies.get(id) + "(" + id + ")" + " has ";
//            GoalieStats playerStats = _goalieStats.get(id);
//            printOut +=  playerStats.getWins() + " wins, " + playerStats.getShutouts() + " shutouts.";
//            printOut += " In " + playerStats.getGamesPlayed() + " games.";
//            printOut += "\nMeaning a pool point contribution of " + String.valueOf(playerStats.getWins()*3 + playerStats.getShutouts()*2);
//
//            Log.d("Vincent", printOut);
//        }
    }
}
