package random.cool.poolapp.pool

import android.content.Context
import random.cool.poolapp.pool.players.Goalie
import random.cool.poolapp.pool.players.Player
import random.cool.poolapp.pool.players.stats.GoalieStats
import random.cool.poolapp.pool.players.stats.PlayerStats
import java.util.*
import kotlin.collections.ArrayList

class StatsManager private constructor() {
    val poolers = PoolerList()
    @JvmField
    var dataReady = false
    fun loadInitialData(context: Context) {
        for (poolerId in PoolerIds.values()) {
            poolers.add(PoolerData(context, poolerId))
        }
        Thread { sortPoolers() }.start()
    }

    private fun areAllPoolersReady(): Boolean {
        for (poolerData in poolers) {
            if (!poolerData.isDataReady) {
                return false
            }
        }
        return true
    }

    private fun sortPoolers() {
        while (!areAllPoolersReady()) { // TODO: this is awful
            try {
                Thread.sleep(200)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }
        for (poolerData in poolers) {
            var totalPoints = poolerData.goals + poolerData.assists + poolerData.totalHatTricks * 2
            totalPoints += poolerData.goalieWins * 3 + poolerData.goalieShutouts * 2
            poolerData.totalPoolPoints = totalPoints
        }
        Collections.sort(poolers) { o1, o2 -> o2.totalPoolPoints - o1.totalPoolPoints }
        dataReady = true
    }

    fun calculatePoolPoints(stats: PlayerStats?): Int {
        return stats!!.goals * PoolPoints.Companion.GOAL_MODIFIER + stats!!.assists * PoolPoints.Companion.ASSISTS_MODIFIER + stats!!.hatTricks * PoolPoints.Companion.HAT_TRICK_MODIFIER
    }

    fun calculatePoolPoints(stats: GoalieStats?): Int {
        return stats!!.wins * PoolPoints.Companion.GOALIE_WINS_MODIFIER + stats!!.shutouts * PoolPoints.Companion.GOALIE_SHUTOUT_MODIFIER
    }

    fun getSortedPlayersList(id: PoolerIds): ArrayList<Player>? {
        val pooler = poolers[id]
        val toReturn = pooler?.players
        Collections.sort(toReturn) { o1, o2 ->
            calculatePoolPoints(o2.stats) - calculatePoolPoints(
                o1.stats
            )
        }
        return toReturn
    }

    fun getSortedGoaliesList(id: PoolerIds): ArrayList<Goalie>? {
        val pooler = poolers[id]
        val toReturn = pooler?.goalies
        Collections.sort(toReturn) { o1, o2 ->
            calculatePoolPoints(o2.stats) - calculatePoolPoints(
                o1.stats
            )
        }
        return toReturn
    }

    companion object {
        @JvmStatic
        var instance: StatsManager? = null
            get() {
                if (field == null) {
                    field = StatsManager()
                }
                return field
            }
            private set
    }
}