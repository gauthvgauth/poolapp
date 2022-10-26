package random.cool.poolapp.pool;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import random.cool.poolapp.pool.stats.GoalieStats;
import random.cool.poolapp.pool.stats.PlayerPosition;
import random.cool.poolapp.pool.stats.PlayerStats;

public class NhlApiHandler {
    // TODO: https://statsapi.web.nhl.com/api/v1/game/ID/boxscore for boxscore
    // TODO: https://statsapi.web.nhl.com/api/v1/people/8477946/stats?stats=gameLog&season=20222023 for game by game
    static NhlApiHandler instance = null;

    static NhlApiHandler getInstance() {
        if (instance == null) {
            instance = new NhlApiHandler();
        }
        return instance;
    }

    private NhlApiHandler() {}

    public PlayerStats getPlayerStats(int playerId) {
//      JSON for player stats is:
//      stats -> parent
//          splits -> Array of all games
//              stat -> Sub-JSON Statistics for the current game
//                  assists -> Assists for this game
//                  goals -> Goals for this game
//              date -> Date of the game
        String jsonString = getStats(playerId);
        int assists = 0, goals = 0, gamesPlayed = 0, hatTricks = 0;
        try {
            JSONObject obj = new JSONObject(jsonString);
            JSONArray statsParent = obj.getJSONArray("stats");
            if (!statsParent.isNull(0)) {
                JSONArray splits = statsParent.getJSONObject(0).getJSONArray("splits");
                gamesPlayed = splits.length();
                for (int i = 0; i < splits.length(); i++) {
                    JSONObject currGame = splits.getJSONObject(i);
                    assert (currGame.getString("season").equals("20222023"));
                    JSONObject stats = currGame.getJSONObject("stat");
                    assists += stats.getInt("assists");
                    int gameGoals = stats.getInt("goals");
                    goals += gameGoals;
                    hatTricks += Math.floorDiv(gameGoals, 3);
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return new PlayerStats(assists, goals, gamesPlayed, hatTricks, PlayerPosition.DEFENSE);
    }

    public GoalieStats getGoalieStats(int playerId) {
//      JSON for goalie stats is:
//      stats -> parent
//          splits -> Array of all games
//              stat -> Sub-JSON Statistics for the current game
//                  shutouts -> 1 if it was a shutout, 0 if not
//              date -> Date of the game
//              isWin -> Whether this game was won
        String jsonString = getStats(playerId);
        int wins = 0, shutouts = 0, gamesPlayed = 0;
        try {
            JSONObject obj = new JSONObject(jsonString);
            JSONArray statsParent = obj.getJSONArray("stats");
            if (!statsParent.isNull(0)) {
                JSONArray splits = statsParent.getJSONObject(0).getJSONArray("splits");
                gamesPlayed = splits.length();
                for (int i = 0; i < splits.length(); i++) {
                    JSONObject currGame = splits.getJSONObject(i);
                    assert (currGame.getString("season").equals("20222023"));
                    wins += currGame.getBoolean("isWin") ? 1 : 0;
                    JSONObject stats = currGame.getJSONObject("stat");
                    shutouts += stats.getInt("shutouts");
                }
            }
//            JSONObject obj = new JSONObject(jsonString);
//            JSONArray statsParent = obj.getJSONArray("stats");
//            if (!statsParent.isNull(0)) {
//                JSONArray splits = statsParent.getJSONObject(0).getJSONArray("splits");
//                if (!splits.isNull(0)) {
//                    JSONObject relevantSplit = splits.getJSONObject(0);
//                    assert (relevantSplit.getString("season").equals("20222023"));
//                    JSONObject stats = relevantSplit.getJSONObject("stat");
//                    wins = stats.getInt("wins");
//                    shutouts = stats.getInt("shutouts");
//                    gamesPlayed = stats.getInt("games");
//                }
//            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return new GoalieStats(wins, shutouts, gamesPlayed);
    }

    private String getStats(int playerId) {
        final String path = "/people/%/stats?stats=gameLog&season=20222023";
        return getJsonFromEndpoint(path.replace("%", String.valueOf(playerId)));
    }

    private String getJsonFromEndpoint(String endpoint) {
        final String baseUrl = "https://statsapi.web.nhl.com/api/v1";
        URL url = null;
        String json = null;
        try {
            url = new URL(baseUrl + endpoint);
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        HttpURLConnection urlConnection = null;
        try {
            urlConnection = (HttpURLConnection) url.openConnection();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            InputStream in = new BufferedInputStream(urlConnection.getInputStream());
            StringBuffer buffer = new StringBuffer();
            String line = "";
            BufferedReader reader = new BufferedReader(new InputStreamReader(in));

            while ((line = reader.readLine()) != null) {
                buffer.append(line+"\n");
            }

            return buffer.toString();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            urlConnection.disconnect();
        }
        return json;
    }
}
