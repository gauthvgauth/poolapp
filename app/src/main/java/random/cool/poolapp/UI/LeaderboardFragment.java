package random.cool.poolapp.UI;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import java.util.Arrays;
import java.util.List;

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

    // Having emojis as position leads to the emojis looking a bit small
    // To adjust, we set the emoji size to be the same as the names
    private void setEmojiPlaceSize(LinearLayout row) {
        TextView positionTextView = row.findViewById(R.id.leaderboardPosition);
        positionTextView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
    }

    private void setPoolerBorderColor(LinearLayout row, int colorId) {
        // Set border to gold
        GradientDrawable background = (GradientDrawable)row.getBackground();
        background.mutate();
        background.setStroke(4, colorId);
    }

    private void setPoolerPointsColor(LinearLayout row, int colorId) {
        // Set points to Gold color
        TextView pointsTextView = row.findViewById(R.id.leaderboardPoints);
        pointsTextView.setTextColor(colorId);
    }

    private void addPodiumRows(LinearLayout table, List top3Poolers) {
        final String crownEmoji = new String(Character.toChars(0x1F451));
        final String silverMedalEmoji = new String(Character.toChars(0x1F948));;
        final String bronzeMedalEmoji = new String(Character.toChars(0x1F949));
        final List<String> emojis = Arrays.asList(crownEmoji,
                silverMedalEmoji,
                bronzeMedalEmoji);
        final List<Integer> colors = Arrays.asList(getResources().getColor(R.color.gold, getActivity().getTheme()),
                getResources().getColor(R.color.silver, getActivity().getTheme()),
                getResources().getColor(R.color.bronze, getActivity().getTheme()));

        for(int i = 0; i < 3; i++) {
            PoolerData currPooler = (PoolerData) top3Poolers.get(i);
            LinearLayout row = createPoolerRow(currPooler, emojis.get(i));
            setPoolerPointsColor(row, colors.get(i));
            setEmojiPlaceSize(row);

            if (i == 0) {
                setPoolerBorderColor(row, getResources().getColor(R.color.gold, getActivity().getTheme()));
            }
            table.addView(row);
        }
    }

    private LinearLayout createPoolerRow(PoolerData pooler, String position) {
        LinearLayout row = (LinearLayout) LayoutInflater.from(getContext()).inflate(R.layout.leaderboard_item, null);
        // Set position number
        TextView positionTextView = row.findViewById(R.id.leaderboardPosition);
        positionTextView.setText(position);

        // Set pooler name
        TextView poolerNameTextView = row.findViewById(R.id.leaderboardPoolerName);
        poolerNameTextView.setText(pooler.getName());

        // Set number of games
        String numberOfGames = String.format(getResources().getString(R.string.total_games), pooler.getTotalGames());
        TextView gamesTextView = row.findViewById(R.id.leaderboardGames);
        gamesTextView.setText(numberOfGames);

        // Set total points
        TextView pointsTextView = row.findViewById(R.id.leaderboardPoints);
        pointsTextView.setText(String.valueOf(pooler.getTotalPoolPoints()));

        // Set weight of current row to 1 so they're all the same size
        LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT,
                1.0f
        );
        row.setLayoutParams(param);

        // Set click on pooler name handling
        row.setId(pooler.getId().ordinal());
        row.setOnClickListener(LeaderboardFragment.this);

        return row;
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
                        LinearLayout table = binding.leaderboardTable;
                        addPodiumRows(table, poolers.subList(0, 3));
                        int position = 4;
                        for (PoolerData pooler: poolers.subList(position-1, poolers.size())) {
                            LinearLayout row = createPoolerRow(pooler, String.valueOf(position));
                            // Add to table
                            table.addView(row);
                            position++;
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