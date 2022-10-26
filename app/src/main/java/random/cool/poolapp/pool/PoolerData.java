package random.cool.poolapp.pool;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import random.cool.poolapp.pool.players.Goalie;
import random.cool.poolapp.pool.players.Player;
import random.cool.poolapp.pool.players.PlayerPosition;
import random.cool.poolapp.pool.players.stats.GoalieStats;
import random.cool.poolapp.pool.players.stats.PlayerStats;
import random.cool.poolapp.utils.FileUtils;

public class PoolerData {
    private PoolerIds _id;
    private Context _context;
    private static final String TAG = PoolerData.class.getName();
    private boolean _dataReady = false;
    private ArrayList<Player> _players = new ArrayList<>();
    private ArrayList<Goalie> _goalies = new ArrayList<>();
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
                _players.add(new Player(playerName, playerId, PlayerPosition.OFFENSE));
            }
            assert (defense.length() == 5);
            for (int i = 0; i < defense.length(); i++) {
                JSONObject inside = defense.getJSONObject(i);
                String playerName = inside.getString("name");
                int playerId = inside.getInt("id");
                _players.add(new Player(playerName, playerId, PlayerPosition.DEFENSE));
            }
            assert (goalies.length() == 2);
            for (int i = 0; i < goalies.length(); i++) {
                JSONObject inside = goalies.getJSONObject(i);
                String playerName = inside.getString("name");
                int playerId = inside.getInt("id");
                _goalies.add(new Goalie(playerName, playerId));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void updateStats() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (Player player : _players) {
                    PlayerStats stats = NhlApiHandler.getInstance().getPlayerStats(player.getId());
                    player.setStats(stats);
                }
                for (Goalie goalie : _goalies) {
                    GoalieStats stats = NhlApiHandler.getInstance().getGoalieStats(goalie.getId());
                    goalie.setStats(stats);
                }
                _dataReady = true;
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

            for(Player player: _players) {
                JSONObject playerJson = new JSONObject();
                playerJson.put("id", player.getId());
                playerJson.put("name", player.getName());

                if(player.getPosition() == PlayerPosition.OFFENSE) {
                    offense.put(playerJson);
                } else {
                    defense.put(playerJson);
                }
            }
            out.put("offense", offense);
            out.put("defense", defense);

            JSONArray goalies = new JSONArray();
            for(Goalie goalie : _goalies) {
                JSONObject player = new JSONObject();
                player.put("id", goalie.getId());
                player.put("name", goalie.getName());
                goalies.put(player);
            }
            out.put("goalies", goalies);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return out;
    }

    public ArrayList<Player> getPlayers() {
        return _players;
    }

    public ArrayList<Goalie> getGoalies() {
        return _goalies;
    }

    public boolean isDataReady() {
        return _dataReady;
    }

    public int getTotalGames() {
        int totalGames = 0;
        for (Player player: _players) {
            totalGames += player.getStats().getGamesPlayed();
        }
        for (Goalie goalie : _goalies) {
            totalGames += goalie.getStats().getGamesPlayed();
        }
        return totalGames;
    }

    public int getGoalieWins() {
        int wins = 0;
        for (Goalie goalie : _goalies) {
            wins += goalie.getStats().getWins();
        }
        return wins;
    }

    public int getGoalieShutouts() {
        int shutouts = 0;
        for (Goalie goalie : _goalies) {
            shutouts += goalie.getStats().getShutouts();
        }
        return shutouts;
    }

    public int getGoals() {
        int goals = 0;
        for (Player player: _players) {
            goals += player.getStats().getGoals();
        }
        return goals;
    }

    public int getAssists() {
        int assists = 0;
        for (Player player: _players) {
            assists += player.getStats().getAssists();
        }
        return assists;
    }

    public int getTotalHatTricks() {
        int hatTricks = 0;
        for (Player player: _players) {
            hatTricks += player.getStats().getHatTricks();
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
