package com.example.test.ui.home

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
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
    private lateinit var lastUpdatedTextView: TextView

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        lastUpdatedTextView = root.findViewById(R.id.lastUpdatedTextView)
        updateLastUpdatedTextView()

        swipeRefreshLayout = binding.swipeRefreshLayout
        swipeRefreshLayout.setOnRefreshListener {
            Log.d("HomeFragment", "Swipe Refresh Successful!")
            loadTournaments()
        }
        viewManager = LinearLayoutManager(requireContext())
        viewAdapter = HomeAdapter(emptyList(), this)

        recyclerView = binding.myRecyclerView.apply {
            layoutManager = viewManager
            adapter = viewAdapter
        }

        loadTournaments()
        return root
    }

    private fun loadTournaments() {
        swipeRefreshLayout.isRefreshing = true
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)

        lifecycleScope.launch {
            try {
                val result = userApi.getUserData()
                if (result.isSuccessful && result.body() != null) {
                    val broadcastTop: BroadcastTop = result.body()!!

                    val activeTournaments = broadcastTop.active?.map { activeItem ->
                        val tour = activeItem.tour
                        run {
                            val location = tour.info.location ?: "Not Available"
                            TournamentInfo(tour.id, tour.name, tour.dates, location)
                        }
                    } ?: emptyList()

                    viewAdapter.updateData(activeTournaments)
                    updateLastUpdatedTextView()

                } else {
                    // Handle the case where the API call was not successful
                    Log.e("HomeFragment", "API call failed: ${result.message()}")
                }
            } catch (e: Exception) {
                // Handle any exceptions that occurred during the API call
                Log.e("HomeFragment", "Error during API call: ${e.message}")
            } finally {
                swipeRefreshLayout.isRefreshing = false
            }
        }
    }

    private fun updateLastUpdatedTextView() {
        val currentDateTime = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(Date())
        val updatedText = getString(R.string.last_updated, currentDateTime)
        lastUpdatedTextView.text = updatedText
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