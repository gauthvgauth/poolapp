package random.cool.poolapp.UI;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import random.cool.poolapp.pool.PoolStatsManager;
import random.cool.poolapp.pool.PoolerData;
import random.cool.poolapp.R;
import random.cool.poolapp.databinding.LeaderboardFragmentBinding;
import random.cool.poolapp.pool.PoolerList;

public class LeaderboardFragment extends Fragment {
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
                        TableLayout table = (TableLayout) binding.leaderboardTable;
                        int i = 1;
                        for (PoolerData pooler: poolers) {
                            TableRow row = (TableRow)LayoutInflater.from(getContext()).inflate(R.layout.leaderboard_item, null);

                            // Set position number
                            ((TextView)row.findViewById(R.id.position)).setText(String.valueOf(i));
                            // Set pooler name
                            ((TextView)row.findViewById(R.id.poolername)).setText(pooler.getName());
                            // Set number of games
                            ((TextView)row.findViewById(R.id.games)).setText(String.valueOf(pooler.getTotalGames()));
                            // Set total points
                            ((TextView)row.findViewById(R.id.points)).setText(String.valueOf(pooler.getTotalPoolPoints()));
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

}