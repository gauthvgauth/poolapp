package random.cool.poolapp.pool.players

import random.cool.poolapp.pool.players.stats.PlayerStats

class Player(var name: String, var id: Int, var position: PlayerPosition) {
    var stats: PlayerStats? = null

}