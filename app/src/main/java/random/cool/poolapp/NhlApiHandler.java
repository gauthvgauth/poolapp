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
    HashMap<Poolers, PoolerData> data;
    NhlApiHandler(Context context) {
        data = new HashMap<>();
        for(Poolers poolerId : Poolers.values()) {
            data.put(poolerId, new PoolerData(context, poolerId));
            break; // TODO: remove after implementing everyone
        }
    }

    public void updatePlayerIds() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                int found = 0;
                ArrayList<Integer> teamIds = getTeamIds();
                Iterator it = teamIds.iterator();
                while (it.hasNext()) {
                    String jsonString = getTeamRoster((Integer) it.next());
                    try {
                        JSONObject obj = new JSONObject(jsonString);
                        JSONArray rosterArray = obj.getJSONArray("roster");
                        for(int i = 0; i < rosterArray.length(); i++) {
                            JSONObject inside = rosterArray.getJSONObject(i);
                            JSONObject person = inside.getJSONObject("person");
                            String name = person.getString("fullName");
                            int id = person.getInt("id");
                            for (PoolerData poolerData : data.values()) {
                                if(poolerData.hasPlayer(name)) {
                                    Log.d("VINCENT", name + " " + id);
                                    found += 1;
                                }
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                Log.d("VINCENT", "FOUND: " + found);
            }
        }).start();
    }

    String getTeamRoster(Integer teamID) {
        String rosterEndpoint = "/teams/%/roster";
        String endpoint = rosterEndpoint.replace("%", String.valueOf(teamID));
        return getJsonFromEndpoint(endpoint);
    }

    ArrayList<Integer> getTeamIds() {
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
            url = new URL(_baseUrl +endpoint);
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
