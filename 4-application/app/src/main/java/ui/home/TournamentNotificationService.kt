package com.example.test.ui.home

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Build
import android.os.IBinder
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.navigation.NavDeepLinkBuilder
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.BroadcastTop
import com.example.test.ui.notifications.GetRetrofitObject
import com.example.test.ui.notifications.TournamentInfo
import com.example.test.ui.notifications.UserApiInterface
import kotlinx.coroutines.*

class TournamentNotificationService : Service() {

    private val serviceScope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var lastTournamentId: String? = null
    private val CHANNEL_ID = "tournament_channel"
    private val NOTIFICATION_ID = 1
    private var isRunning = false
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate() {
        super.onCreate()
        sharedPreferences = getSharedPreferences("TournamentPrefs", Context.MODE_PRIVATE)
        lastTournamentId = sharedPreferences.getString("lastTournamentId", null)
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (!isRunning) {
            isRunning = true

            createNotificationChannel()
            val notification = NotificationCompat.Builder(this, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("Tournament Updates")
                .setContentText("Checking for new tournaments...")
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .build()

            startForeground(NOTIFICATION_ID, notification)
            Log.d("TournamentService", "Foreground notification started")
            startTournamentCheckLoop()
        }
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        isRunning = false
        serviceScope.cancel()
    }

    private fun startTournamentCheckLoop() {
        serviceScope.launch {
            while (isRunning) {
                checkNewTournaments()
                delay(10000)
            }
        }
    }

    private suspend fun checkNewTournaments() {
            val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)
            val result = userApi.getUserData()
            if (result.isSuccessful && result.body() != null) {
                val broadcastTop: BroadcastTop = result.body()!!
                val activeTournaments = broadcastTop.active?.map {
                    val tour = it.tour
                    TournamentInfo(
                        tour.id,
                        tour.name,
                        tour.dates,
                        tour.info.location ?: "Not Available"
                    )
                } ?: emptyList()

                val latestTournament = activeTournaments.firstOrNull()
                if (latestTournament != null && latestTournament.id != lastTournamentId) {
                    lastTournamentId = latestTournament.id
                    with(sharedPreferences.edit()) {
                        putString("lastTournamentId", lastTournamentId)
                        apply()
                    }
                    sendNewTournamentNotification(latestTournament)
                }
            }
    }

    private fun sendNewTournamentNotification(tournament: TournamentInfo) {
        createNotificationChannel()

        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("New Tournament!")
            .setContentText("${tournament.name} is starting soon!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        with(NotificationManagerCompat.from(this)) {
            if (ActivityCompat.checkSelfPermission(
                    this@TournamentNotificationService,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            )
            notify(NOTIFICATION_ID, builder.build())
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Tournament Notifications"
            val descriptionText = "Notifications for new tournaments"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}