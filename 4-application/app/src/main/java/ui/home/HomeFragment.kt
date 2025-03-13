package com.example.test.ui.home

import com.example.test.ui.home.MyAdapter
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.mob_dev_portfolio.databinding.FragmentHomeBinding
import com.example.test.ui.notifications.BroadcastTop
import com.example.test.ui.notifications.GetRetrofitObject
import com.example.test.ui.notifications.TournamentInfo
import com.example.test.ui.notifications.UserApiInterface
import kotlinx.coroutines.launch

class HomeFragment : Fragment(), MyAdapter.OnItemClickListener {

    private var _binding: FragmentHomeBinding? = null
    private lateinit var recyclerView: RecyclerView
    private lateinit var viewAdapter: MyAdapter
    private lateinit var viewManager: RecyclerView.LayoutManager

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        viewManager = LinearLayoutManager(requireContext())
        viewAdapter = MyAdapter(emptyList(), this) // Pass 'this' as the listener

        recyclerView = binding.myRecyclerView.apply {
            layoutManager = viewManager
            adapter = viewAdapter
        }

        loadTournaments()
        return root
    }

    private fun loadTournaments() {
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)

        lifecycleScope.launch {
            try {
                val result = userApi.getUserData()
                if (result.isSuccessful && result.body() != null) {
                    val broadcastTop: BroadcastTop = result.body()!!

                    val activeTournaments = broadcastTop.active?.mapNotNull { activeItem ->
                        val tour = activeItem.tour
                        if (tour != null && tour.info != null) {
                            val location = tour.info.location ?: "No Location"
                            TournamentInfo(tour.name, tour.dates, location)
                        } else {
                            null
                        }
                    } ?: emptyList()

                    viewAdapter.updateData(activeTournaments)

                } else {
                    Log.e("API_ERROR", "Something went wrong! Code: ${result.code()}")
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Exception: ${e.message}")
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun onItemClick(tournament: TournamentInfo) {
        Log.d("HomeFragment", "Clicked on tournament: ${tournament.name}")
        findNavController().navigate(R.id.action_homeFragment_to_tournamentDetailFragment)
    }
}