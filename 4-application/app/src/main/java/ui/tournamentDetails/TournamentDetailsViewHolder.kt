package com.example.test.ui.tournamentDetails

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.TourActive

class TournamentDetailsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tournamentNameTextView: TextView = itemView.findViewById(R.id.tournamentNameTextView)
    val lastUpdatedTextView: TextView = itemView.findViewById(R.id.lastUpdatedTextView)
    val tournamentWebsiteTextView: TextView = itemView.findViewById(R.id.tournamentWebsiteTextView)
    val tournamentLocationTextView: TextView = itemView.findViewById(R.id.tournamentLocationTextView)
    val tournamentPlayersTextView: TextView = itemView.findViewById(R.id.tournamentPlayersTextView)
    val tournamentTimeControlTextView: TextView = itemView.findViewById(R.id.tournamentTimeControlTextView)
    val tournamentFormatTextView: TextView = itemView.findViewById(R.id.tournamentFormatTextView)

    fun bind(tour: TourActive) {
        tournamentNameTextView.text = tour.name ?: "Not Available"
        tournamentWebsiteTextView.text = "Website: ${tour.info.website ?: "Not Available"}"
        tournamentLocationTextView.text = "Location: ${tour.info.location ?: "Not Available"}"
        tournamentPlayersTextView.text = "Players: ${tour.info.players ?: "Not Available"}"
        tournamentTimeControlTextView.text = "Time Control: ${tour.info.tc ?: "Not Available"}"
        tournamentFormatTextView.text = "Format: ${tour.info.format ?: "Not Available"}"
    }
}