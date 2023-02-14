package random.cool.poolapp.pool

import org.json.JSONException
import org.json.JSONObject
import random.cool.poolapp.pool.players.stats.GoalieStats
import random.cool.poolapp.pool.players.stats.PlayerStats
import java.io.*
import java.net.HttpURLConnection
import java.net.MalformedURLException
import java.net.URL

class NhlApiHandler private constructor() {
    companion object {
        // TODO: https://statsapi.web.nhl.com/api/v1/game/ID/boxscore for boxscore
        // TODO: https://statsapi.web.nhl.com/api/v1/people/8477946/stats?stats=gameLog&season=20222023 for game by game

        fun getPlayerStats(playerId: Int): PlayerStats {
//      JSON for player stats is:
//      stats -> parent
//          splits -> Array of all games
//              stat -> Sub-JSON Statistics for the current game
//                  assists -> Assists for this game
//                  goals -> Goals for this game
//              date -> Date of the game
            val jsonString = getStats(playerId)
            var assists = 0
            var goals = 0
            var gamesPlayed = 0
            var hatTricks = 0
            try {
                val obj = JSONObject(jsonString)
                val statsParent = obj.getJSONArray("stats")
                if (!statsParent.isNull(0)) {
                    val splits = statsParent.getJSONObject(0).getJSONArray("splits")
                    gamesPlayed = splits.length()
                    for (i in 0 until splits.length()) {
                        val currGame = splits.getJSONObject(i)
                        assert(currGame.getString("season") == "20222023")
                        val stats = currGame.getJSONObject("stat")
                        assists += stats.getInt("assists")
                        val gameGoals = stats.getInt("goals")
                        goals += gameGoals
                        hatTricks += Math.floorDiv(gameGoals, 3)
                    }
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return PlayerStats(assists, goals, gamesPlayed, hatTricks)
        }

        fun getGoalieStats(playerId: Int): GoalieStats {
//      JSON for goalie stats is:
//      stats -> parent
//          splits -> Array of all games
//              stat -> Sub-JSON Statistics for the current game
//                  shutouts -> 1 if it was a shutout, 0 if not
//              date -> Date of the game
//              isWin -> Whether this game was won
            val jsonString = getStats(playerId)
            var wins = 0
            var shutouts = 0
            var gamesPlayed = 0
            try {
                val obj = JSONObject(jsonString)
                val statsParent = obj.getJSONArray("stats")
                if (!statsParent.isNull(0)) {
                    val splits = statsParent.getJSONObject(0).getJSONArray("splits")
                    gamesPlayed = splits.length()
                    for (i in 0 until splits.length()) {
                        val currGame = splits.getJSONObject(i)
                        assert(currGame.getString("season") == "20222023")
                        wins += if (currGame.getBoolean("isWin")) 1 else 0
                        val stats = currGame.getJSONObject("stat")
                        shutouts += stats.getInt("shutouts")
                    }
                }
            } catch (e: JSONException) {
                e.printStackTrace()
            }
            return GoalieStats(wins, shutouts, gamesPlayed)
        }

        private fun getStats(playerId: Int): String? {
            val path = "/people/%/stats?stats=gameLog&season=20222023"
            return getJsonFromEndpoint(path.replace("%", playerId.toString()))
        }

        private fun getJsonFromEndpoint(endpoint: String): String? {
            val baseUrl = "https://statsapi.web.nhl.com/api/v1"
            var url: URL? = null
            val json: String? = null
            try {
                url = URL(baseUrl + endpoint)
            } catch (e: MalformedURLException) {
                e.printStackTrace()
            }
            var urlConnection: HttpURLConnection? = null
            try {
                urlConnection = url!!.openConnection() as HttpURLConnection
            } catch (e: IOException) {
                e.printStackTrace()
            }
            try {
                val input: InputStream = BufferedInputStream(urlConnection!!.inputStream)
                val buffer = StringBuffer()
                var line: String? = ""
                val reader = BufferedReader(InputStreamReader(input))
                while (line != null) {
                    buffer.append(line+"\n")
                    line = reader.readLine()
                }
//                while (reader.readLine().also { line = it } != null) {
//                    buffer.append(
//                        line.trimIndent()
//                    )
//                }
                return buffer.toString()
            } catch (e: IOException) {
                e.printStackTrace()
            } finally {
                urlConnection!!.disconnect()
            }
            return json
        }
    }
}