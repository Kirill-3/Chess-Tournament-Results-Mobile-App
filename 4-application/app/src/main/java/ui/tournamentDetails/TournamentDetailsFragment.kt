package com.example.test.ui.tournamentDetails

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.example.mob_dev_portfolio.R

class TournamentDetailsFragment : Fragment() {
    private val args: TournamentDetailsFragmentArgs by navArgs()
    private lateinit var textTournamentId: TextView


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_tournament_detail, container, false)
        textTournamentId = view.findViewById(R.id.text_tournament_id)

        val tournamentId = args.tournamentId

        textTournamentId.text = "Tournament ID: $tournamentId"

        return view
    }
}
