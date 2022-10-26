package random.cool.poolapp.UI;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;

import random.cool.poolapp.R;
import random.cool.poolapp.databinding.DetailsFragmentBinding;
import random.cool.poolapp.pool.PoolStatsManager;
import random.cool.poolapp.pool.PoolerIds;
import random.cool.poolapp.pool.players.Goalie;
import random.cool.poolapp.pool.players.Player;
import random.cool.poolapp.pool.players.stats.GoalieStats;
import random.cool.poolapp.pool.players.stats.PlayerStats;

public class PoolerDetailsFragment extends Fragment {
    private DetailsFragmentBinding binding;

    @Override
    public View onCreateView(
            LayoutInflater inflater, ViewGroup container,
            Bundle savedInstanceState
    ) {
        assert getArguments() != null;
        int id = getArguments().getInt("poolerId");
        Log.d("Vincent", "GOT ID1: " + String.valueOf(id));
        binding = DetailsFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    private void fillTables(PoolerIds id) {
        fillPlayersTable(id);
        fillGoaliesTable(id);
    }

    private void fillPlayersTable(PoolerIds id) {
        ArrayList<Player> sortedPlayers = PoolStatsManager.getInstance().getSortedPlayersList(id);

        TableLayout playersTable = (TableLayout) binding.playersGrid;
        for(Player player: sortedPlayers) {
            PlayerStats stats = player.getStats();
            TableRow row = (TableRow)LayoutInflater.from(getContext()).inflate(R.layout.player_item, null);

            // Set player name
            TextView playerNameTextView = (TextView) row.findViewById(R.id.playerName);
            playerNameTextView.setText(player.getName());
            // Set games
            TextView playerGames = (TextView) row.findViewById(R.id.gamesPlayed);
            playerGames.setText(String.valueOf(stats.getGamesPlayed()));
            // Set goals
            TextView playerGoals = (TextView) row.findViewById(R.id.goals);
            playerGoals.setText(String.valueOf(stats.getGoals()));
            // Set assists
            TextView playerAssists = (TextView) row.findViewById(R.id.assists);
            playerAssists.setText(String.valueOf(stats.getAssists()));
            // Set hat tricks
            TextView hatTricks = (TextView) row.findViewById(R.id.hatTricks);
            hatTricks.setText(String.valueOf(stats.getHatTricks()));
            // Set total pool points
            TextView poolPoints = (TextView) row.findViewById(R.id.points);
            poolPoints.setText(String.valueOf(PoolStatsManager.getInstance().calculatePoolPoints(stats)));
            playersTable.addView(row);
        }
    }

    private void fillGoaliesTable(PoolerIds id) {
        ArrayList<Goalie> sortedGoalies = PoolStatsManager.getInstance().getSortedGoaliesList(id);

        TableLayout goaliesTable = (TableLayout) binding.goaliesGrid;
        for(Goalie player: sortedGoalies) {
            GoalieStats stats = player.getStats();
            TableRow row = (TableRow)LayoutInflater.from(getContext()).inflate(R.layout.goalie_item, null);

            // Set player name
            TextView playerNameTextView = (TextView) row.findViewById(R.id.playerName);
            playerNameTextView.setText(player.getName());
            // Set games
            TextView playerGames = (TextView) row.findViewById(R.id.gamesPlayed);
            playerGames.setText(String.valueOf(stats.getGamesPlayed()));
            // Set goals
            TextView playerGoals = (TextView) row.findViewById(R.id.wins);
            playerGoals.setText(String.valueOf(stats.getWins()));
            // Set assists
            TextView playerAssists = (TextView) row.findViewById(R.id.shutouts);
            playerAssists.setText(String.valueOf(stats.getShutouts()));
            // Set total pool points
            TextView poolPoints = (TextView) row.findViewById(R.id.points);
            poolPoints.setText(String.valueOf(PoolStatsManager.getInstance().calculatePoolPoints(stats)));
            goaliesTable.addView(row);
        }
    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        int id = getArguments().getInt("poolerId");
        Log.d("Vincent", "GOT ID2: " + String.valueOf(id));

        fillTables(PoolerIds.values()[id]);
        requireActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}