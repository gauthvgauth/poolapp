package random.cool.poolapp.pool

import android.util.Log
import org.json.JSONException
import org.json.JSONObject
import random.cool.poolapp.pool.players.stats.GoalieStats
import random.cool.poolapp.pool.players.stats.PlayerStats
import uniffi.Rustypool.Context
import java.io.*
import java.net.HttpURLConnection
import java.net.MalformedURLException
import java.net.URL
import kotlin.system.measureNanoTime
import kotlin.system.measureTimeMillis

class NhlApiHandler private constructor() {
    companion object {
        // TODO: https://statsapi.web.nhl.com/api/v1/game/ID/boxscore for boxscore
        // TODO: https://statsapi.web.nhl.com/api/v1/people/8477946/stats?stats=gameLog&season=20222023 for game by game
        val context = Context()
        fun getPlayerStats(playerId: Int): PlayerStats {
            val stats = context.getPlayerStats(playerId.toUInt())
            return PlayerStats(stats.assists.toInt(), stats.goals.toInt(), stats.games.toInt(), stats.hatTricks.toInt())
        }

        fun getGoalieStats(playerId: Int): GoalieStats {
            val stats = context.getGoalieStats(playerId.toUInt())
            return GoalieStats(stats.wins.toInt(), stats.shutouts.toInt(), stats.games.toInt())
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