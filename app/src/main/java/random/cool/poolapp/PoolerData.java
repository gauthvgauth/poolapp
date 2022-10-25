package random.cool.poolapp;

import android.content.Context;
import android.util.Log;

import androidx.core.util.Pools;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

public class PoolerData {
    private Poolers _id;
    private Context _context;
    private static final String TAG = PoolerData.class.getName();
    private boolean _dataReady = false;

    public PlayerStats getStatsForPlayer(String playerName) {
        String nameToUse = playerName.toUpperCase(Locale.ROOT);
        if (_offense.containsKey(nameToUse)) {
            return _playerStats.get(_offense.get(nameToUse));
        } else if (_defense.containsKey(nameToUse)) {
            return _playerStats.get(_defense.get(nameToUse));
        }
        return new PlayerStats(0, 0, 0);
    }

    public GoalieStats getStatsForGoalie(String goalieName) {
        String nameToUse = goalieName.toUpperCase(Locale.ROOT);
        return _goalieStats.get(_goalies.get(nameToUse));
    }

    private HashMap<String, Integer> _offense;
    private HashMap<String, Integer> _defense;
    private HashMap<String, Integer> _goalies;
    private HashMap<Integer, PlayerStats> _playerStats;
    private HashMap<Integer, GoalieStats> _goalieStats;

    PoolerData(Context context, Poolers id) {
        _offense = new HashMap<>();
        _defense = new HashMap<>();
        _goalies = new HashMap<>();
        _playerStats = new HashMap<>();
        _goalieStats = new HashMap<>();
        _context = context;
        _id = id;
        loadDataFromJSON();
        updateStats();
    }

    private void loadDataFromJSON() {
        String fileName = PoolerHelper.getPoolerDataFileName(_id);
        try {
            JSONObject obj = new JSONObject(loadJson(fileName)); // TODO: fix warning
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
                _offense.put(playerName, playerId);
            }
            assert (defense.length() == 5);
            for (int i = 0; i < defense.length(); i++) {
                JSONObject inside = defense.getJSONObject(i);
                String playerName = inside.getString("name");
                int playerId = inside.getInt("id");
                _defense.put(playerName, playerId);
            }
            assert (goalies.length() == 2);
            for (int i = 0; i < goalies.length(); i++) {
                JSONObject inside = goalies.getJSONObject(i);
                String playerName = inside.getString("name");
                int playerId = inside.getInt("id");
                _goalies.put(playerName, playerId);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void updateStats() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                for (int playerId : _offense.values()) {
                    PlayerStats stats = NhlApiHandler.getInstance().getPlayerStats(playerId);
                    _playerStats.put(playerId, stats);
                }
                for (int playerId : _defense.values()) {
                    PlayerStats stats = NhlApiHandler.getInstance().getPlayerStats(playerId);
                    _playerStats.put(playerId, stats);
                }
                for (int goalieId : _goalies.values()) {
                    GoalieStats stats = NhlApiHandler.getInstance().getGoalieStats(goalieId);
                    _goalieStats.put(goalieId, stats);
                }
                _dataReady = true;
                Log.d("vincent", "done updating");
            }
        }).start();
    }

    private String loadJson(String fileName) {
        String json = null;
        try {
            InputStream is = _context.getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }

    public boolean hasPlayer(String playerName) {
        return _offense.containsKey(playerName.toUpperCase(Locale.ROOT)) ||
                _defense.containsKey(playerName.toUpperCase(Locale.ROOT)) ||
                _goalies.containsKey(playerName.toUpperCase(Locale.ROOT));
    }

    public void updateId(String playerName, int id) {
        String nameToUse = playerName.toUpperCase(Locale.ROOT);
        if (_offense.containsKey(nameToUse)) {
            _offense.replace(nameToUse, id);
        } else if (_defense.containsKey(nameToUse)) {
            _defense.replace(nameToUse, id);
        } else if (_goalies.containsKey(nameToUse)) {
            _goalies.replace(nameToUse, id);
        }
    }

    private JSONObject createJSON() {
        JSONObject out = new JSONObject();
        try {
            out.put("id", _id.ordinal());
            out.put("name", PoolerHelper.getPoolerName(_id));
            JSONArray offense = new JSONArray();
            for(String playerName : _offense.keySet()) {
                JSONObject player = new JSONObject();
                player.put("id", _offense.get(playerName));
                player.put("name", playerName);
                offense.put(player);
            }
            out.put("offense", offense);

            JSONArray defense = new JSONArray();
            for(String playerName : _defense.keySet()) {
                JSONObject player = new JSONObject();
                player.put("id", _defense.get(playerName));
                player.put("name", playerName);
                defense.put(player);
            }
            out.put("defense", defense);

            JSONArray goalies = new JSONArray();
            for(String playerName : _goalies.keySet()) {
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

    public void writeToFile() {
        try {
            String filename = PoolerHelper.getPoolerDataFileName(_id);
            JSONObject toWrite = createJSON();
            Log.d("VINCENT", _context.getExternalFilesDir(null).getAbsolutePath() + "/" + filename);
            File file = new File(_context.getExternalFilesDir(null).getAbsolutePath() + "/" + filename);
            Writer writer = new BufferedWriter(new FileWriter(file));
            writer.write(toWrite.toString());
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public HashMap<String, Integer> getOffense() {
        return _offense;
    }

    public HashMap<String, Integer> getDefense() {
        return _defense;
    }

    public HashMap<String, Integer> getGoalies() {
        return _goalies;
    }

    public boolean isDataReady() {
        return _dataReady;
    }
}
