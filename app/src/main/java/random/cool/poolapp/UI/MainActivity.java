package random.cool.poolapp.UI;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import random.cool.poolapp.R;
import random.cool.poolapp.databinding.ActivityMainBinding;
import random.cool.poolapp.pool.PoolStatsManager;

public class MainActivity extends AppCompatActivity {
    private AppBarConfiguration appBarConfiguration;
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.toolbar);

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        appBarConfiguration = new AppBarConfiguration.Builder(navController.getGraph()).build();
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);

        PoolStatsManager.getInstance().loadInitialData(getApplicationContext());

//        navController.addOnDestinationChangedListener( new NavController.OnDestinationChangedListener() {
//            @Override
//            public void onDestinationChanged(@NonNull NavController controller, @NonNull NavDestination destination, @Nullable Bundle arguments) {
//                if (destination.getId() == R.id.action_leaderboard_to_details) {
//                    if (arguments != null) {
//                        int value = arguments.getInt("poolerId");
//                        String name = PoolStatsManager.getInstance().getPoolers().get(PoolerIds.values()[value]).getName();
//
//                        destination.setLabel(name);
//                    }
//                }
//
//            }
//        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        // TODO: might not be needed, delete when navigation implemented
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, appBarConfiguration)
                || super.onSupportNavigateUp();
    }
}