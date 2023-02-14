package random.cool.poolapp.pool

import android.content.Context
import android.util.Log
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import random.cool.poolapp.pool.NhlApiHandler.Companion
import random.cool.poolapp.pool.NhlApiHandler
import random.cool.poolapp.pool.PoolerData
import random.cool.poolapp.pool.players.Goalie
import random.cool.poolapp.pool.players.Player
import random.cool.poolapp.pool.players.PlayerPosition
import random.cool.poolapp.utils.FileUtils

class PoolerData internal constructor(private val _context: Context, val id: PoolerIds) {
    var isDataReady = false
        private set
    val players = ArrayList<Player>()
    val goalies = ArrayList<Goalie>()
    var totalPoolPoints = 0

    init {
        loadDataFromJSON()
        updateStats()
    }

    private fun loadDataFromJSON() {
        val fileName = PoolerHelper.getPoolerDataFileName(id)
        try {
            val obj = JSONObject(FileUtils.loadFromAssets(_context, fileName)) // TODO: fix warning
            val id = obj.getInt("id")
            val name = obj.getString("name")
            val offense = obj.getJSONArray("offense")
            val defense = obj.getJSONArray("defense")
            val goaliesJson = obj.getJSONArray("goalies")
            Log.d(TAG, "$name $id")
            assert(offense.length() == 10)
            for (i in 0 until offense.length()) {
                val inside = offense.getJSONObject(i)
                val playerName = inside.getString("name")
                val playerId = inside.getInt("id")
                players.add(Player(playerName, playerId, PlayerPosition.OFFENSE))
            }
            assert(defense.length() == 5)
            for (i in 0 until defense.length()) {
                val inside = defense.getJSONObject(i)
                val playerName = inside.getString("name")
                val playerId = inside.getInt("id")
                players.add(Player(playerName, playerId, PlayerPosition.DEFENSE))
            }
            assert(goaliesJson.length() == 2)
            for (i in 0 until goaliesJson.length()) {
                val inside = goaliesJson.getJSONObject(i)
                val playerName = inside.getString("name")
                val playerId = inside.getInt("id")
                goalies.add(Goalie(playerName, playerId))
            }
        } catch (e: JSONException) {
            e.printStackTrace()
        }
    }

    private fun updateStats() {
        Thread(object : Runnable {
            override fun run() {
                for (player in players) {
                    val stats = NhlApiHandler.getPlayerStats(player.id)
                    player.stats = stats
                }
                for (goalie in goalies) {
                    val stats = NhlApiHandler.getGoalieStats(goalie.id)
                    goalie.stats = stats
                }
                isDataReady = true
            }
        }).start()
    }

    private fun createJSON(): JSONObject {
        val out = JSONObject()
        try {
            out.put("id", id.ordinal)
            out.put("name", PoolerHelper.getPoolerName(id))
            val offense = JSONArray()
            val defense = JSONArray()
            for (player in players) {
                val playerJson = JSONObject()
                playerJson.put("id", player.id)
                playerJson.put("name", player.name)
                if (player.position == PlayerPosition.OFFENSE) {
                    offense.put(playerJson)
                } else {
                    defense.put(playerJson)
                }
            }
            out.put("offense", offense)
            out.put("defense", defense)
            val goalies = JSONArray()
            for (goalie in this.goalies) {
                val player = JSONObject()
                player.put("id", goalie.id)
                player.put("name", goalie.name)
                goalies.put(player)
            }
            out.put("goalies", goalies)
        } catch (e: JSONException) {
            e.printStackTrace()
        }
        return out
    }

    val totalGames: Int
        get() {
            var totalGames = 0
            for (player in players) {
                totalGames += player.stats!!.gamesPlayed
            }
            for (goalie in goalies) {
                totalGames += goalie.stats!!.gamesPlayed
            }
            return totalGames
        }
    val goalieWins: Int
        get() {
            var wins = 0
            for (goalie in goalies) {
                wins += goalie.stats!!.wins
            }
            return wins
        }
    val goalieShutouts: Int
        get() {
            var shutouts = 0
            for (goalie in goalies) {
                shutouts += goalie.stats!!.shutouts
            }
            return shutouts
        }
    val goals: Int
        get() {
            var goals = 0
            for (player in players) {
                goals += player.stats!!.goals
            }
            return goals
        }
    val assists: Int
        get() {
            var assists = 0
            for (player in players) {
                assists += player.stats!!.assists
            }
            return assists
        }
    val totalHatTricks: Int
        get() {
            var hatTricks = 0
            for (player in players) {
                hatTricks += player.stats!!.hatTricks
            }
            return hatTricks
        }
    val name: String?
        get() = PoolerHelper.getPoolerName(id)

    fun debugInfo() {
        Log.d(
            "Vincent",
            "Pooler " + PoolerHelper.getPoolerName(id) + " total pool points: " + totalPoolPoints
        )
        Log.d("Vincent", "$goals goals, $totalHatTricks hattricks, $assists assists, ")
        Log.d("Vincent", "$goalieWins wins $goalieShutouts shutouts")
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

    companion object {
        private val TAG = PoolerData::class.java.name
    }
}