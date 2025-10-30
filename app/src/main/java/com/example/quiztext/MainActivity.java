// In your MainActivity.java
package com.example.quiztext;

import android.os.Bundle;
import android.view.Window;
import androidx.core.view.WindowCompat;

import com.example.quiztext.ui.dashboard.DashboardFragment;
import com.example.quiztext.ui.home.HomeFragment;
import com.example.quiztext.ui.notifications.NotificationsFragment;
import com.google.ai.client.generativeai.BuildConfig;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.example.quiztext.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    Fragment homeFragment = new HomeFragment();
    Fragment notificationsFragment = new NotificationsFragment();
    Fragment dashboardFragment = new DashboardFragment();
    Fragment activeFragment = homeFragment;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        getSupportFragmentManager().beginTransaction().add(R.id.nav_host_fragment_activity_main, dashboardFragment, "3").hide(dashboardFragment).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.nav_host_fragment_activity_main, notificationsFragment, "2").hide(notificationsFragment).commit();
        getSupportFragmentManager().beginTransaction().add(R.id.nav_host_fragment_activity_main , homeFragment, "1").commit(); // Show home first
        navView.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.navigation_home) {
                getSupportFragmentManager().beginTransaction().hide(activeFragment).show(homeFragment).commit();
                activeFragment = homeFragment;
                return true;

            } else if (id == R.id.navigation_notifications) {
                getSupportFragmentManager().beginTransaction().hide(activeFragment).show(notificationsFragment).commit();
                activeFragment = notificationsFragment;
                return true;

            } else if (id == R.id.navigation_dashboard) {
                getSupportFragmentManager().beginTransaction().hide(activeFragment).show(dashboardFragment).commit();
                activeFragment = dashboardFragment;
                return true;
            }

            return false;
        });


    }


    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        return navController.navigateUp() || super.onSupportNavigateUp();
    }
    public void goQuiz() {
        getSupportFragmentManager().beginTransaction()
                .hide(activeFragment)
                .show(dashboardFragment)
                .commit();
        BottomNavigationView navView = findViewById(R.id.nav_view);
        navView.setSelectedItemId(R.id.navigation_dashboard);
        activeFragment = dashboardFragment;
    }
    public void goSaves() {
        getSupportFragmentManager().beginTransaction()
                .hide(activeFragment)
                .show(notificationsFragment)
                .commit();
        activeFragment = notificationsFragment;
    }
}
