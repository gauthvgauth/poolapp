package random.cool.poolapp.UI

import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.util.Log
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.NavHostFragment
import random.cool.poolapp.R
import random.cool.poolapp.databinding.LeaderboardFragmentBinding
import random.cool.poolapp.pool.PoolerData
import random.cool.poolapp.pool.PoolerHelper.getPoolerName
import random.cool.poolapp.pool.PoolerIds
import random.cool.poolapp.pool.StatsManager.Companion.instance
import java.util.*

class LeaderboardFragment : Fragment(), View.OnClickListener {
    private var binding: LeaderboardFragmentBinding? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = LeaderboardFragmentBinding.inflate(inflater, container, false)
        return binding!!.root
    }

    // Having emojis as position leads to the emojis looking a bit small
    // To adjust, we set the emoji size to be the same as the names
    private fun setEmojiPlaceSize(row: LinearLayout) {
        val positionTextView = row.findViewById<TextView>(R.id.leaderboardPosition)
        positionTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20f)
    }

    private fun setPoolerBorderColor(row: LinearLayout, colorId: Int) {
        // Set border to gold
        val background = row.background as GradientDrawable
        background.mutate()
        background.setStroke(4, colorId)
    }

    private fun setPoolerPointsColor(row: LinearLayout, colorId: Int) {
        // Set points to Gold color
        val pointsTextView = row.findViewById<TextView>(R.id.leaderboardPoints)
        pointsTextView.setTextColor(colorId)
    }

    private fun addPodiumRows(table: LinearLayout, top3Poolers: List<*>) {
        val crownEmoji = String(Character.toChars(0x1F451))
        val silverMedalEmoji = String(Character.toChars(0x1F948))
        val bronzeMedalEmoji = String(Character.toChars(0x1F949))
        val emojis = Arrays.asList(
            crownEmoji,
            silverMedalEmoji,
            bronzeMedalEmoji
        )
        val colors = Arrays.asList(
            resources.getColor(R.color.gold, activity!!.theme),
            resources.getColor(R.color.silver, activity!!.theme),
            resources.getColor(R.color.bronze, activity!!.theme)
        )
        for (i in 0..2) {
            val currPooler = top3Poolers[i] as PoolerData
            val row = createPoolerRow(currPooler, emojis[i])
            setPoolerPointsColor(row, colors[i])
            setEmojiPlaceSize(row)
            if (i == 0) {
                setPoolerBorderColor(row, resources.getColor(R.color.gold, activity!!.theme))
            }
            table.addView(row)
        }
    }

    private fun createPoolerRow(pooler: PoolerData, position: String): LinearLayout {
        val row =
            LayoutInflater.from(context).inflate(R.layout.leaderboard_item, null) as LinearLayout
        // Set position number
        val positionTextView = row.findViewById<TextView>(R.id.leaderboardPosition)
        positionTextView.text = position

        // Set pooler name
        val poolerNameTextView = row.findViewById<TextView>(R.id.leaderboardPoolerName)
        poolerNameTextView.text = pooler.name

        // Set number of games
        val numberOfGames =
            String.format(resources.getString(R.string.total_games), pooler.totalGames)
        val gamesTextView = row.findViewById<TextView>(R.id.leaderboardGames)
        gamesTextView.text = numberOfGames

        // Set total points
        val pointsTextView = row.findViewById<TextView>(R.id.leaderboardPoints)
        pointsTextView.text = pooler.totalPoolPoints.toString()

        // Set weight of current row to 1 so they're all the same size
        val param = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            1.0f
        )
        row.layoutParams = param

        // Set click on pooler name handling
        row.id = pooler.id.ordinal
        row.setOnClickListener(this@LeaderboardFragment)
        return row
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Thread {
            while (!instance!!.dataReady) {
                try { // TODO: this is awful
                    Thread.sleep(200)
                } catch (e: InterruptedException) {
                    e.printStackTrace()
                }
            }
            requireActivity().runOnUiThread {
                val poolers = instance!!.poolers
                val table = binding!!.leaderboardTable
                addPodiumRows(table, poolers.subList(0, 3))
                var position = 4
                for (pooler in poolers.subList(position - 1, poolers.size)) {
                    val row = createPoolerRow(pooler, position.toString())
                    // Add to table
                    table.addView(row)
                    position++
                }
            }
        }.start()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        binding = null
    }

    override fun onClick(v: View) {
        val args = Bundle()
        Log.d("Vincent", "SENDING ID: " + v.id.toString())
        args.putInt("poolerId", v.id)
        args.putString("playerName", getPoolerName(PoolerIds.values()[v.id]))
        NavHostFragment.findNavController(this@LeaderboardFragment)
            .navigate(R.id.action_leaderboard_to_details, args)
    }
}