package random.cool.poolapp;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Locale;

public class PoolerData {
    Poolers _id;
    Context _context;
    private static final String TAG = PoolerData.class.getName();
    ArrayList<String> _offense;
    ArrayList<String> _defense;
    ArrayList<String> _goalies;

    PoolerData(Context context, Poolers id) {
        _offense = new ArrayList<>();
        _defense = new ArrayList<>();
        _goalies = new ArrayList<>();
        _context = context;
        _id = id;
        loadData();
    }

    private void loadData() {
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
                String playerId = inside.getString("id");
                _offense.add(playerName);
//                Log.d(TAG, "Player " + playerName + " has id " + playerId);
            }
            assert (defense.length() == 5);
            for (int i = 0; i < defense.length(); i++) {
                JSONObject inside = defense.getJSONObject(i);
                String playerName = inside.getString("name");
                String playerId = inside.getString("id");
                _defense.add(playerName);
//                Log.d(TAG, "Player " + playerName + " has id " + playerId);
            }
            assert (goalies.length() == 2);
            for (int i = 0; i < goalies.length(); i++) {
                JSONObject inside = goalies.getJSONObject(i);
                String playerName = inside.getString("name");
                String playerId = inside.getString("id");
                _goalies.add(playerName);
//                Log.d(TAG, "Player " + playerName + " has id " + playerId);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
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
        return _offense.contains(playerName.toUpperCase(Locale.ROOT)) ||
                _defense.contains(playerName.toUpperCase(Locale.ROOT)) ||
                _goalies.contains(playerName.toUpperCase(Locale.ROOT));
    }
}
