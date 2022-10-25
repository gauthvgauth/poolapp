package random.cool.poolapp;

import android.content.Context;
import android.util.Log;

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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class NhlApiHandler {
    private String _baseUrl = "https://statsapi.web.nhl.com/api/v1";
    static NhlApiHandler instance = null;

    static NhlApiHandler getInstance() {
        if (instance == null) {
            instance = new NhlApiHandler();
        }
        return instance;
    }

    private NhlApiHandler() {
    }

    public PlayerStats getPlayerStats(int playerId) {
//      JSON for player stats is:
//      stats -> parent
//          splits -> Array of different seasons asked for
//              season -> Season of the split
//              stat -> Sub-JSON Statistics for the current split
//                  assists -> Assists for this split
//                  goals -> Goals for this split
//                  games -> Games played for this split
        String jsonString = getStats(playerId);
        int assists = 0, goals = 0, gamesPlayed = 0;
        try {
            JSONObject obj = new JSONObject(jsonString);
            JSONArray statsParent = obj.getJSONArray("stats");
            if (!statsParent.isNull(0)) {
                JSONArray splits = statsParent.getJSONObject(0).getJSONArray("splits");
                if (!splits.isNull(0)) {
                    JSONObject relevantSplit = splits.getJSONObject(0);
                    assert (relevantSplit.getString("season").equals("20222023"));
                    JSONObject stats = relevantSplit.getJSONObject("stat");
                    assists = stats.getInt("assists");
                    goals = stats.getInt("goals");
                    gamesPlayed = stats.getInt("games");
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return new PlayerStats(assists, goals, gamesPlayed);
    }

    public GoalieStats getGoalieStats(int playerId) {
//      JSON for goalie stats is:
//      stats -> parent
//          splits -> Array of different seasons asked for
//              season -> Season of the split
//              stat -> Sub-JSON Statistics for the current split
//                  shutouts -> Shutouts for this split
//                  wins -> Wins for this split
//                  games -> Games played for this split
        String jsonString = getStats(playerId);
        int wins = 0, shutouts = 0, gamesPlayed = 0;
        try {
            JSONObject obj = new JSONObject(jsonString);
            JSONArray statsParent = obj.getJSONArray("stats");
            if (!statsParent.isNull(0)) {
                JSONArray splits = statsParent.getJSONObject(0).getJSONArray("splits");
                if (!splits.isNull(0)) {
                    JSONObject relevantSplit = splits.getJSONObject(0);
                    assert (relevantSplit.getString("season").equals("20222023"));
                    JSONObject stats = relevantSplit.getJSONObject("stat");
                    wins = stats.getInt("wins");
                    shutouts = stats.getInt("shutouts");
                    gamesPlayed = stats.getInt("games");
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        return new GoalieStats(wins, shutouts, gamesPlayed);
    }

    private String getStats(int playerId) {
        final String path = "/people/%/stats?stats=statsSingleSeason&season=20222023";
        return getJsonFromEndpoint(path.replace("%", String.valueOf(playerId)));
    }

    // Unused, used for initial mapping of player name to ID
    public void updatePlayerIds() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                int found = 0;
                ArrayList<Integer> teamIds = getTeamIds();
                for (Integer teamId : teamIds) {
                    String jsonString = getTeamRoster(teamId);
                    try {
                        JSONObject obj = new JSONObject(jsonString);
                        JSONArray rosterArray = obj.getJSONArray("roster");
                        for (int i = 0; i < rosterArray.length(); i++) {
                            JSONObject inside = rosterArray.getJSONObject(i);
                            JSONObject person = inside.getJSONObject("person");
                            String name = person.getString("fullName");
                            int id = person.getInt("id");
//                            for (PoolerData poolerData : data.values()) {
//                                if (poolerData.hasPlayer(name)) {
//                                    poolerData.updateId(name, id);
//                                    found += 1;
//                                }
//                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                Log.d("VINCENT", "FOUND: " + found);
//                for (PoolerData poolerData : data.values()) {
//                    poolerData.writeToFile();
//                }
            }
        }).start();
    }

    public String getTeamRoster(Integer teamID) {
        String rosterEndpoint = "/teams/%/roster";
        String endpoint = rosterEndpoint.replace("%", String.valueOf(teamID));
        return getJsonFromEndpoint(endpoint);
    }

    public ArrayList<Integer> getTeamIds() {
        ArrayList<Integer> ids = new ArrayList<>();
        String endpoint = "/teams";
        String teams = getJsonFromEndpoint(endpoint);
        try {
            JSONObject obj = new JSONObject(teams);
            JSONArray teamsArray = obj.getJSONArray("teams");
            for(int i = 0; i < teamsArray.length(); i++) {
                JSONObject inside = teamsArray.getJSONObject(i);
                int id = inside.getInt("id");
                ids.add(id);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return ids;
    }

    private String getJsonFromEndpoint(String endpoint) {
        URL url = null;
        String json = null;
        try {
            url = new URL(_baseUrl + endpoint);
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
