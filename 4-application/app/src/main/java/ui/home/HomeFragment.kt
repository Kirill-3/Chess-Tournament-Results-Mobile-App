package com.example.test.ui.home

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.widget.SearchView
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.mob_dev_portfolio.R
import com.example.mob_dev_portfolio.databinding.FragmentHomeBinding
import com.example.test.ui.notifications.BroadcastTop
import com.example.test.ui.notifications.GetRetrofitObject
import com.example.test.ui.notifications.TournamentInfo
import com.example.test.ui.notifications.UserApiInterface
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeFragment : Fragment(), HomeAdapter.OnItemClickListener {

    private var _binding: FragmentHomeBinding? = null
    private lateinit var recyclerView: RecyclerView
    private lateinit var viewAdapter: HomeAdapter
    private lateinit var viewManager: RecyclerView.LayoutManager
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private lateinit var searchView: SearchView
    private var originalTournamentList = mutableListOf<TournamentInfo>()
    private var lastTournamentId: String? = null
    private val CHANNEL_ID = "tournament_channel"
    private val NOTIFICATION_ID = 1

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        searchView = binding.searchView
        swipeRefreshLayout = binding.swipeRefreshLayout
        recyclerView = binding.myRecyclerView

        swipeRefreshLayout.setOnRefreshListener {
            loadTournaments()
        }
        viewManager = LinearLayoutManager(requireContext())

        viewAdapter = HomeAdapter(originalTournamentList, mutableListOf(), this, ::sendTextView)

        recyclerView.apply {
            layoutManager = viewManager
            adapter = viewAdapter
        }
        loadTournaments()

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                viewAdapter.searchQuery = query ?: ""
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                viewAdapter.searchQuery = newText ?: ""
                return true
            }
        })
        return root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    requireContext(),
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            } else {
                Log.d("HomeFragment", "Notifications permission already granted")
            }
        }
    }
    private val requestPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission(),
        ) { isGranted: Boolean ->
            if (isGranted) {
                Log.d("HomeFragment", "Notifications permission granted")
            } else {
                Log.d("HomeFragment", "Notifications permission denied")
            }
        }

    private fun loadTournaments() {
        swipeRefreshLayout.isRefreshing = true
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)

        lifecycleScope.launch {
            try {
                val result = userApi.getUserData()
                if (result.isSuccessful && result.body() != null) {
                    val broadcastTop: BroadcastTop = result.body()!!

                    val activeTournaments = broadcastTop.active?.map {
                        val tour = it.tour
                        TournamentInfo(tour.id, tour.name, tour.dates, tour.info.location ?: "Not Available")
                    } ?: emptyList()
                    originalTournamentList = activeTournaments.toMutableList()
                    viewAdapter.updateData(activeTournaments)

                    val latestTournament = activeTournaments.firstOrNull()
                    if (latestTournament != null && latestTournament.id != lastTournamentId) {
                        lastTournamentId = latestTournament.id
                        sendNewTournamentNotification(latestTournament)
                    }
                }
            } finally {
                swipeRefreshLayout.isRefreshing = false
            }
        }
    }

    private fun sendNewTournamentNotification(tournament: TournamentInfo) {
        createNotificationChannel()
        val builder = NotificationCompat.Builder(requireContext(), CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("New Tournament!")
            .setContentText("${tournament.name} is starting soon!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        with(NotificationManagerCompat.from(requireContext())) {
            if (ActivityCompat.checkSelfPermission(
                    requireContext(),
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                Log.d("HomeFragment", "Notification permission not granted")
                return
            }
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
                requireContext().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }



    private fun sendTextView(textView: TextView) {
        updateLastUpdatedTextView(textView)
    }

    private fun updateLastUpdatedTextView(textView: TextView) {
        val currentDateTime = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
        val updatedText = getString(R.string.last_updated, currentDateTime)
        textView.text = updatedText
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onItemClick(tournament: TournamentInfo) {
        val action = HomeFragmentDirections.actionHomeFragmentToTournamentDetailFragment(tournament.id)
        findNavController().navigate(action)
    }
}
