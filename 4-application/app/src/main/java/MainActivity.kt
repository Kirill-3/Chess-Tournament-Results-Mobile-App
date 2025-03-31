package com.example.test

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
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
import com.example.test.ui.home.TournamentCheckWorker
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPreferences: SharedPreferences
    private val PREF_DARK_MODE = "dark_mode"
    private var darkModeMenuItem: MenuItem? = null
    private val NOTIFICATIONS_ENABLED_KEY = "notifications_enabled"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        sharedPreferences = getPreferences(Context.MODE_PRIVATE)

        val navView: BottomNavigationView = binding.navView

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment_activity_main) as NavHostFragment
        val navController = navHostFragment.navController

        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.navigation_home, R.id.navigation_settings
            )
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
        applyDarkMode(isDarkModeEnabled())

        // Uncomment to demonstrate that notifications work
       /* Handler(Looper.getMainLooper()).postDelayed({
            enqueueTestWork()
        }, 5000)*/

        // Comment this out to disable periodic checking
        if (areNotificationsEnabled()) {
            startTournamentCheckWork()
        } else {
            Log.d("MainActivity", "Notifications disabled on startup, not scheduling work.")
        }
    }
    private fun areNotificationsEnabled(): Boolean {
        return getSharedPreferences("SettingsPrefs", Context.MODE_PRIVATE)
            .getBoolean(NOTIFICATIONS_ENABLED_KEY, false)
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

    private fun isDarkModeEnabled(): Boolean {
        return sharedPreferences.getBoolean(PREF_DARK_MODE, false)
    }

    private fun saveDarkModeState(isDarkModeEnabled: Boolean) {
        val editor = sharedPreferences.edit()
        editor.putBoolean(PREF_DARK_MODE, isDarkModeEnabled)
        editor.apply()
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
        applyDarkMode(isDarkModeEnabled())
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_dark_mode -> {
                val currentDarkModeState = isDarkModeEnabled()
                saveDarkModeState(!currentDarkModeState)
                applyDarkMode(!currentDarkModeState)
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