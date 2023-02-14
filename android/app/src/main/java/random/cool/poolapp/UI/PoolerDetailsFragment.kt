package random.cool.poolapp.UI

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import random.cool.poolapp.R
import random.cool.poolapp.databinding.DetailsFragmentBinding
import random.cool.poolapp.pool.PoolerIds
import random.cool.poolapp.pool.StatsManager.Companion.instance
import random.cool.poolapp.pool.players.PlayerPosition

class PoolerDetailsFragment : Fragment() {
    private var binding: DetailsFragmentBinding? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = DetailsFragmentBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    private fun fillTables(id: PoolerIds) {
        fillPlayersTable(id)
        fillGoaliesTable(id)
    }

    private fun fillPlayersTable(id: PoolerIds) {
        val sortedPlayers = instance!!.getSortedPlayersList(id)
        val playersTable = binding!!.forwardsGrid
        for (player in sortedPlayers!!) {
            val stats = player!!.stats
            val row =
                LayoutInflater.from(context).inflate(R.layout.forward_item, null) as LinearLayout

            // Set player name
            val playerNameTextView = row.findViewById<TextView>(R.id.playerName)
            playerNameTextView.text = player.name
            // Set player position
            val positionTextView = row.findViewById<TextView>(R.id.forwardPosition)
            // TODO: We should have the actual position from Stats API
            positionTextView.text =
                if (player.position === PlayerPosition.OFFENSE) "Forward" else "Defenseman"
            // Set games
            val playerGames = row.findViewById<TextView>(R.id.gamesPlayed)
            playerGames.text = stats!!.gamesPlayed.toString()
            // Set goals
            val playerGoals = row.findViewById<TextView>(R.id.goals)
            playerGoals.text = stats.goals.toString()
            // Set assists
            val playerAssists = row.findViewById<TextView>(R.id.assists)
            playerAssists.text = stats.assists.toString()
            // Set hat tricks
            val hatTricks = row.findViewById<TextView>(R.id.hatTricks)
            hatTricks.text = stats.hatTricks.toString()
            // Set total pool points
            val poolPoints = row.findViewById<TextView>(R.id.points)
            poolPoints.text = instance!!.calculatePoolPoints(stats).toString()
            playersTable.addView(row)
        }
    }

    private fun fillGoaliesTable(id: PoolerIds) {
        val sortedGoalies = instance!!.getSortedGoaliesList(id)
        val goaliesTable = binding!!.goaliesGrid
        for (player in sortedGoalies!!) {
            val stats = player!!.stats
            val row =
                LayoutInflater.from(context).inflate(R.layout.goalie_item, null) as LinearLayout

            // Set player name
            val playerNameTextView = row.findViewById<TextView>(R.id.playerName)
            playerNameTextView.text = player.name
            // Set games
            val playerGames = row.findViewById<TextView>(R.id.gamesPlayed)
            playerGames.text = stats!!.gamesPlayed.toString()
            // Set goals
            val playerGoals = row.findViewById<TextView>(R.id.wins)
            playerGoals.text = stats.wins.toString()
            // Set assists
            val playerAssists = row.findViewById<TextView>(R.id.shutouts)
            playerAssists.text = stats.shutouts.toString()
            // Set total pool points
            val poolPoints = row.findViewById<TextView>(R.id.points)
            poolPoints.text = instance!!.calculatePoolPoints(stats).toString()
            goaliesTable.addView(row)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val id = arguments!!.getInt("poolerId")
        fillTables(PoolerIds.values()[id])
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }
}