package random.cool.poolapp.UI;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import random.cool.poolapp.R;
import random.cool.poolapp.databinding.LeaderboardFragmentBinding;
import random.cool.poolapp.pool.PoolStatsManager;
import random.cool.poolapp.pool.PoolerData;
import random.cool.poolapp.pool.PoolerHelper;
import random.cool.poolapp.pool.PoolerIds;
import random.cool.poolapp.pool.PoolerList;

public class LeaderboardFragment extends Fragment implements TextView.OnClickListener {
    private LeaderboardFragmentBinding binding;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState) {
        binding = LeaderboardFragmentBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }

    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        new Thread(new Runnable() {
            @Override
            public void run() {
                while(!PoolStatsManager.getInstance().dataReady) {
                    try { // TODO: this is awful
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                requireActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        PoolerList poolers = PoolStatsManager.getInstance().getPoolers();
                        LinearLayout table = (LinearLayout) binding.leaderboardTable;
                        int i = 1;
                        for (PoolerData pooler: poolers) {
                            LinearLayout row = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.leaderboard_item, null);

                            // Set position number
                            ((TextView)row.findViewById(R.id.leaderboardPosition)).setText(String.valueOf(i));
                            // Set pooler name
                            TextView poolerNameTextView = (TextView) row.findViewById(R.id.leaderboardPoolerName);
                            poolerNameTextView.setText(pooler.getName());
                            // Set number of games

                            String numberOfGames = String.format(getResources().getString(R.string.total_games), pooler.getTotalGames());
                            ((TextView)row.findViewById(R.id.leaderboardGames)).setText(numberOfGames);
                            // Set total points
                            ((TextView)row.findViewById(R.id.leaderboardPoints)).setText(String.valueOf(pooler.getTotalPoolPoints()));
                            LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(
                                    LinearLayout.LayoutParams.MATCH_PARENT,
                                    LinearLayout.LayoutParams.WRAP_CONTENT,
                                    1.0f
                            );
                            row.setLayoutParams(param);
                            // Set click on pooler name
                            row.setId(pooler.getId().ordinal());
                            row.setOnClickListener(LeaderboardFragment.this);
                            // Add to table
                            table.addView(row);
                            i++;
                        }
                    }
                });
            }
        }).start();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onClick(View v) {
        Bundle args = new Bundle();
        Log.d("Vincent", "SENDING ID: " + String.valueOf(v.getId()));
        args.putInt("poolerId", v.getId());
        args.putString("playerName", PoolerHelper.getPoolerName(PoolerIds.values()[v.getId()]));
        NavHostFragment.findNavController(LeaderboardFragment.this)
                .navigate(R.id.action_leaderboard_to_details, args);
    }
}