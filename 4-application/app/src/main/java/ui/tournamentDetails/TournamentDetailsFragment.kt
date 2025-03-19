package com.example.test.ui.tournamentDetails

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.example.mob_dev_portfolio.databinding.FragmentTournamentDetailBinding
import com.example.test.ui.notifications.Game
import com.example.test.ui.notifications.GetRetrofitObject
import com.example.test.ui.notifications.RoundInfo
import com.example.test.ui.notifications.TourActive
import com.example.test.ui.notifications.UserApiInterface
import kotlinx.coroutines.launch

class TournamentDetailsFragment : Fragment(), RoundAdapter.OnRoundClickListener {

    private var _binding: FragmentTournamentDetailBinding? = null
    private val binding get() = _binding!!
    private val args: TournamentDetailsFragmentArgs by navArgs()
    private lateinit var roundAdapter: RoundAdapter
    private var roundList: List<RoundInfo> = emptyList()
    private val gameMap = mutableMapOf<String, List<Game>>()
    private lateinit var swipeRefreshLayout: SwipeRefreshLayout
    private var tour: TourActive? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTournamentDetailBinding.inflate(inflater, container, false)
        val root: View = binding.root

        swipeRefreshLayout = binding.swipeRefreshLayout
        setupRecyclerView()
        loadTournamentDetails(args.tournamentId)

        swipeRefreshLayout.setOnRefreshListener {
            refreshData(args.tournamentId)
        }

        return root
    }

    private fun setupRecyclerView() {
        roundAdapter = RoundAdapter(roundList, this, gameMap, tour)
        binding.roundRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = roundAdapter
        }
    }

    private fun loadTournamentDetails(tournamentId: String) {
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)
        lifecycleScope.launch {
            val topResult = userApi.getUserData()
            val top = topResult.body()

            if (top != null) {
                val activeItem = top.active?.find { it.tour.id == tournamentId }
                tour = activeItem?.tour
                if (tour != null)
                    roundAdapter.updateTour(tour!!)

            }
            val tournamentResult = userApi.getTournamentData(tournamentId)
            val tournament = tournamentResult.body()
            if (tournament != null) {
                roundList = tournament.rounds
                roundAdapter.updateData(tournament.rounds)
                tournament.rounds.forEach { round ->
                    loadRoundGames(tournamentId, round, userApi)
                }
            }
        }
    }

    private fun refreshData(tournamentId: String) {
        swipeRefreshLayout.isRefreshing = true
        loadTournamentDetails(tournamentId)
        swipeRefreshLayout.isRefreshing = false
    }

    private fun loadRoundGames(tournamentId: String, round: RoundInfo, userApi: UserApiInterface) {
        lifecycleScope.launch {
            val gameResult = userApi.getRoundGames(tournamentId, round.slug, round.id)
            val roundGamesResponse = gameResult.body()
            if (roundGamesResponse != null) {
                gameMap[round.id] = roundGamesResponse.games
                roundAdapter.notifyDataSetChanged()
            }
            swipeRefreshLayout.isRefreshing = false
        }
    }

    override fun onRoundClick(round: RoundInfo) {
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}