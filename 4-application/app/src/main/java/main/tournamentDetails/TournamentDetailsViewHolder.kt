package com.example.test.main.tournamentDetails

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.main.dataAndAPI.TourActive

/**
 * ViewHolder class for displaying tournament details within a RecyclerView.
 * Holds references to UI components and binds tournament data to the views.
 **/
class TournamentDetailsViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tournamentNameTextView: TextView = itemView.findViewById(R.id.tournamentNameTextView)
    val lastUpdatedTextView: TextView = itemView.findViewById(R.id.lastUpdatedTextView)
    val tournamentWebsiteTextView: TextView = itemView.findViewById(R.id.tournamentWebsiteTextView)
    val tournamentLocationTextView: TextView = itemView.findViewById(R.id.tournamentLocationTextView)
    val tournamentTimeControlTextView: TextView = itemView.findViewById(R.id.tournamentTimeControlTextView)
    val tournamentFormatTextView: TextView = itemView.findViewById(R.id.tournamentFormatTextView)

    fun bind(tour: TourActive) {
        tournamentNameTextView.text = tour.name ?: "Not Available"
        tournamentWebsiteTextView.text = "Website: ${tour.info.website ?: "Not Available"}"
        tournamentLocationTextView.text = "Location: ${tour.info.location ?: "Not Available"}"
        tournamentTimeControlTextView.text = "Time Control: ${tour.info.tc ?: "Not Available"}"
        tournamentFormatTextView.text = "Format: ${tour.info.format ?: "Not Available"}"
    }
}