package com.example.test.ui.tournamentDetails

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.navArgs
import com.example.mob_dev_portfolio.R
import com.example.mob_dev_portfolio.databinding.FragmentTournamentDetailBinding
import com.example.test.ui.notifications.GetRetrofitObject
import com.example.test.ui.notifications.RoundInfo
import com.example.test.ui.notifications.UserApiInterface
import kotlinx.coroutines.launch

class TournamentDetailsFragment : Fragment() {

    private var _binding: FragmentTournamentDetailBinding? = null
    private val binding get() = _binding!!
    private val args: TournamentDetailsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTournamentDetailBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val tournamentId = args.tournamentId

        loadTournamentDetails(tournamentId)

        return root
    }

    private fun loadTournamentDetails(tournamentId: String) {
        val userApi = GetRetrofitObject.getInstance().create(UserApiInterface::class.java)

        lifecycleScope.launch {
                val result = userApi.getTournamentData(tournamentId)
                if (result.isSuccessful) {
                    val responseBody = result.body()
                    if (responseBody != null) {
                        val rounds: List<RoundInfo> = responseBody.rounds
                        createRoundButtons(rounds)
                    }
                }
        }
    }

    private fun createRoundButtons(rounds: List<RoundInfo>) {
        val buttonContainer: LinearLayout = binding.roundButtonsContainer

        buttonContainer.removeAllViews()

        for (round in rounds) {
            val button = Button(requireContext())
            button.text = round.name
            buttonContainer.addView(button)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

