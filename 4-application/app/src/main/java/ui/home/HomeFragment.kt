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
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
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
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout

    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        swipeRefreshLayout = root.findViewById(R.id.swipeRefreshLayout)


        swipeRefreshLayout.setOnRefreshListener {
            Log.d("HomeFragment", "Swipe Refresh Successful!")
            loadTournaments()
        }
        viewManager = LinearLayoutManager(requireContext())
        viewAdapter = MyAdapter(emptyList(), this)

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
                val result = userApi.getUserData()
                if (result.isSuccessful && result.body() != null) {
                    val broadcastTop: BroadcastTop = result.body()!!

                    val activeTournaments = broadcastTop.active?.map { activeItem ->
                        val tour = activeItem.tour
                        run {
                            val location = tour.info.location ?: "Unknown Location"
                            TournamentInfo(tour.id, tour.name, tour.dates, location)
                        }
                    } ?: emptyList()

                    viewAdapter.updateData(activeTournaments)
                    swipeRefreshLayout.isRefreshing = false
                }
        }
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