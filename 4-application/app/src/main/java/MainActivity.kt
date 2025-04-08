package com.example.test

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.ContextCompat
import androidx.core.view.WindowCompat
import androidx.lifecycle.lifecycleScope
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.mob_dev_portfolio.R
import com.example.mob_dev_portfolio.databinding.ActivityMainBinding
import com.example.test.main.home.TournamentCheckWorker
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import java.util.concurrent.TimeUnit

/**
 * Main activity for the application, responsible for initializing UI components,
 * handling navigation, and managing user preferences such as dark mode and notifications.
 *
 * - Uses Jetpack Navigation for fragment transitions.
 * - Utilizes Jetpack DataStore for persisting user settings.
 * - Implements WorkManager to schedule periodic background tasks.
 *
 * https://developer.android.com/develop/background-work/background-tasks/persistent/getting-started
 *
 * https://developer.android.com/develop/background-work/background-tasks/broadcasts
 *
 **/
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var darkModeMenuItem: MenuItem? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        val navView: BottomNavigationView = binding.navView

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment_activity_main) as NavHostFragment
        val navController = navHostFragment.navController

        val appBarConfiguration = AppBarConfiguration(
            setOf(R.id.navigation_home, R.id.navigation_settings)
        )

        if (!ConnectivityHelper.isInternetAvailable(this)) {
            if (ConnectivityHelper.isAirplaneModeOn(this)) {
                showMessage("Airplane mode is on!")
            } else {
                showMessage("No internet connection. Please check your connection!")
            }
        }

        setupActionBarWithNavController(navController, appBarConfiguration)
        navView.setupWithNavController(navController)

        lifecycleScope.launch {
            MainDataStore.isDarkModeEnabled(applicationContext).collectLatest { isDarkMode ->
                applyDarkMode(isDarkMode)
            }
        }

        lifecycleScope.launch {
            MainDataStore.areNotificationsEnabled(applicationContext).collectLatest { isEnabled ->
                if (isEnabled) {
                    startTournamentCheckWork()
                } else {
                    Log.d("MainActivity", "Notifications disabled on startup, not scheduling work.")
                }
            }
        }
    }

    fun startTournamentCheckWork() {
        Log.d("MainActivity", "Starting Tournament Check Work")

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val tournamentCheckRequest = PeriodicWorkRequestBuilder<TournamentCheckWorker>(
            repeatInterval = 15,
            repeatIntervalTimeUnit = TimeUnit.MINUTES
        )
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueueUniquePeriodicWork(
            "tournament_check_work",
            ExistingPeriodicWorkPolicy.KEEP,
            tournamentCheckRequest
        )
    }

    private fun enqueueTestWork() {
        Log.d("MainActivity", "Enqueuing OneTimeWorkRequest for test")
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val testWorkRequest = OneTimeWorkRequestBuilder<TournamentCheckWorker>()
            .setConstraints(constraints)
            .build()

        WorkManager.getInstance(this).enqueue(testWorkRequest)

        Handler(Looper.getMainLooper()).postDelayed({
            enqueueTestWork()
        }, TimeUnit.SECONDS.toMillis(10))
    }

    private fun showMessage(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }

    private fun applyDarkMode(isDarkModeEnabled: Boolean) {
        val mode = if (isDarkModeEnabled) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }
        AppCompatDelegate.setDefaultNightMode(mode)

        val icon = if (isDarkModeEnabled) R.drawable.ic_light_mode else R.drawable.ic_dark_mode
        darkModeMenuItem?.icon = ContextCompat.getDrawable(this, icon)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        darkModeMenuItem = menu.findItem(R.id.action_dark_mode)

        lifecycleScope.launch {
            MainDataStore.isDarkModeEnabled(applicationContext).collectLatest { isDarkMode ->
                applyDarkMode(isDarkMode)
            }
        }
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_dark_mode -> {
                lifecycleScope.launch {
                    val currentDarkModeState = MainDataStore.isDarkModeEnabled(applicationContext).first()
                    MainDataStore.setDarkMode(applicationContext, !currentDarkModeState)
                }
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
