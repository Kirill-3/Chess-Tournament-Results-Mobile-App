package com.example.test.main.home

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.mob_dev_portfolio.R
import com.example.test.main.dataAndAPI.BroadcastTop
import com.example.test.main.dataAndAPI.GetRetrofitObject
import com.example.test.main.dataAndAPI.TournamentInfo
import com.example.test.main.dataAndAPI.UserApiInterface
import kotlinx.coroutines.*

/**
 * Background worker for checking new tournaments.
 *
 * This worker runs periodically to fetch the latest tournament data from the API.
 * If a new tournament is detected, it sends a notification to the user.
 *
 * https://developer.android.com/develop/ui/views/notifications/build-notification
 *
 * @param appContext The application context.
 * @param workerParams Parameters required for worker execution.
 **/
class TournamentCheckWorker(appContext: Context, workerParams: WorkerParameters) :
    CoroutineWorker(appContext, workerParams) {

    private val CHANNEL_ID = "tournament_channel"
    private val NOTIFICATION_ID = 1

    init {
        createNotificationChannel()
    }

    override suspend fun doWork(): Result {
        val lastTournamentId = TournamentDataStore.getLastTournamentId(applicationContext)
        Log.d("TournamentCheckWorker", "Loaded lastTournamentId: $lastTournamentId")

        delay(2000)

        return try {
            val apiService = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)
            val result = apiService.getTournaments()

            if (result.isSuccessful && result.body() != null) {
                val broadcastTop: BroadcastTop = result.body()!!
                val activeTournaments = broadcastTop.active?.map {
                    TournamentInfo(
                        id = it.tour.id ?: "Not Available",
                        name = it.tour.name ?: "Not Available",
                        dates = it.tour.dates ?: emptyList(),
                        location = it.tour.info.location ?: "Not Available"
                    )
                } ?: emptyList()

                val latestTournament = activeTournaments.firstOrNull()
                if (latestTournament != null && latestTournament.id != lastTournamentId) {
                    Log.d("TournamentCheckWorker", "New tournament detected: ${latestTournament.name}")

                    TournamentDataStore.saveLastTournamentId(applicationContext, latestTournament.id)
                    sendNewTournamentNotification(latestTournament)
                } else {
                    Log.d("TournamentCheckWorker", "No new tournaments found.")
                }

                Result.success()
            } else {
                Log.e("TournamentCheckWorker", "API call failed: ${result.code()} - ${result.message()}")
                Result.failure()
            }
        } catch (e: Exception) {
            Log.e("TournamentCheckWorker", "Error checking tournaments: ${e.message}", e)
            Result.failure()
        }


        // To test this functionality:
        /*return if (fakeTournament.id != lastTournamentId) {
            Log.d("TournamentCheckWorker", "New tournament detected: ${fakeTournament.name}")

            lastTournamentId = fakeTournament.id
            with(sharedPreferences.edit()) {
                putString("lastTournamentId", lastTournamentId)
                apply()
            }

            sendNewTournamentNotification(fakeTournament)
            Result.success()
        } else {
            Log.d("TournamentCheckWorker", "No new tournaments found.")
            Result.success()
        }*/
    }

    private fun sendNewTournamentNotification(tournament: TournamentInfo) {
        createNotificationChannel()

        val builder = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_round)
            .setContentTitle("New Tournament!")
            .setContentText("${tournament.name} is starting soon!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        with(NotificationManagerCompat.from(applicationContext)) {
            if (ActivityCompat.checkSelfPermission(
                    applicationContext,
                    Manifest.permission.POST_NOTIFICATIONS
                ) == PackageManager.PERMISSION_GRANTED
            ) {
                notify(NOTIFICATION_ID, builder.build())
            }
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
                applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}
