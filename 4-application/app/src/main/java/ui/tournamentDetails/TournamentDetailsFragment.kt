package com.example.test.ui.tournamentDetails

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mob_dev_portfolio.databinding.FragmentTournamentDetailBinding
import com.example.test.ui.notifications.GetRetrofitObject
import com.example.test.ui.notifications.RoundInfo
import com.example.test.ui.notifications.UserApiInterface
import kotlinx.coroutines.launch

class TournamentDetailsFragment : Fragment(), RoundAdapter.OnRoundClickListener {

    private var _binding: FragmentTournamentDetailBinding? = null
    private val binding get() = _binding!!
    private val args: TournamentDetailsFragmentArgs by navArgs()
    private lateinit var roundAdapter: RoundAdapter
    private var roundList: List<RoundInfo> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTournamentDetailBinding.inflate(inflater, container, false)
        val root: View = binding.root

        setupRecyclerView()
        loadTournamentDetails(args.tournamentId)

        return root
    }

    private fun setupRecyclerView() {
        roundAdapter = RoundAdapter(roundList, this)
        binding.roundRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = roundAdapter
        }
    }

    private fun loadTournamentDetails(tournamentId: String) {
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)
        lifecycleScope.launch {
            val result = userApi.getTournamentData(tournamentId)
            if (result.isSuccessful) {
                if (result.body() != null) {
                    val rounds: List<RoundInfo> = result.body()!!.rounds
                    roundAdapter.updateData(rounds)

                }
            }
        }
    }

    override fun onRoundClick(round: RoundInfo) {
        // Handle button click (e.g., open round details)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}