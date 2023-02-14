package random.cool.poolapp.pool.players.stats

class PlayerStats(val assists: Int, val goals: Int, val gamesPlayed: Int, val hatTricks: Int) {

    val points: Int
        get() = assists + goals
}