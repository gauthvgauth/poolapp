package random.cool.poolapp.initialLoading

class InitialLoading { // Unused, was used to map the players to their ID's in the NHL API's system
    // TODO: make this compile? Maybe?
    // Unused, used for initial mapping of player name to ID
    //    public void updatePlayerIds() {
    //        new Thread(new Runnable() {
    //            @Override
    //            public void run() {
    //                int found = 0;
    //                ArrayList<Integer> teamIds = getTeamIds();
    //                for (Integer teamId : teamIds) {
    //                    String jsonString = getTeamRoster(teamId);
    //                    try {
    //                        JSONObject obj = new JSONObject(jsonString);
    //                        JSONArray rosterArray = obj.getJSONArray("roster");
    //                        for (int i = 0; i < rosterArray.length(); i++) {
    //                            JSONObject inside = rosterArray.getJSONObject(i);
    //                            JSONObject person = inside.getJSONObject("person");
    //                            String name = person.getString("fullName");
    //                            int id = person.getInt("id");
    ////                            for (PoolerData poolerData : data.values()) {
    ////                                if (poolerData.hasPlayer(name)) {
    ////                                    poolerData.updateId(name, id);
    ////                                    found += 1;
    ////                                }
    ////                            }
    //                        }
    //                    } catch (JSONException e) {
    //                        e.printStackTrace();
    //                    }
    //                }
    //                Log.d("VINCENT", "FOUND: " + found);
    ////                for (PoolerData poolerData : data.values()) {
    ////                    poolerData.writeToFile();
    ////                }
    //            }
    //        }).start();
    //    }
    //
    //    public String getTeamRoster(Integer teamID) {
    //        String rosterEndpoint = "/teams/%/roster";
    //        String endpoint = rosterEndpoint.replace("%", String.valueOf(teamID));
    //        return getJsonFromEndpoint(endpoint);
    //    }
    //
    //    public ArrayList<Integer> getTeamIds() {
    //        ArrayList<Integer> ids = new ArrayList<>();
    //        String endpoint = "/teams";
    //        String teams = getJsonFromEndpoint(endpoint);
    //        try {
    //            JSONObject obj = new JSONObject(teams);
    //            JSONArray teamsArray = obj.getJSONArray("teams");
    //            for(int i = 0; i < teamsArray.length(); i++) {
    //                JSONObject inside = teamsArray.getJSONObject(i);
    //                int id = inside.getInt("id");
    //                ids.add(id);
    //            }
    //        } catch (JSONException e) {
    //            e.printStackTrace();
    //        }
    //        return ids;
    //    }
    // From PlayerData
    // TODO: move this to some kind of "initial setup class", only used for initial mapping of ids to player
    //    public boolean hasPlayer(String playerName) {
    //        return _offense.containsKey(playerName.toUpperCase(Locale.ROOT)) ||
    //                _defense.containsKey(playerName.toUpperCase(Locale.ROOT)) ||
    //                _goalies.containsKey(playerName.toUpperCase(Locale.ROOT));
    //    }
    //
    //    public void updateId(String playerName, int id) {
    //        String nameToUse = playerName.toUpperCase(Locale.ROOT);
    //        if (_offense.containsKey(nameToUse)) {
    //            _offense.replace(nameToUse, id);
    //        } else if (_defense.containsKey(nameToUse)) {
    //            _defense.replace(nameToUse, id);
    //        } else if (_goalies.containsKey(nameToUse)) {
    //            _goalies.replace(nameToUse, id);
    //        }
    //    }
}