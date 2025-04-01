package com.example.test.main.tournamentDetails

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.main.dataAndAPI.Player

/**
 * ViewHolder class for displaying individual game items in a RecyclerView.
 *
 * @param itemView The view representing a single item in the list.
 * @param listener The listener for handling player click events.
 **/
class GameViewHolder(itemView: View, private val listener: OnPlayerClickListener) :
    RecyclerView.ViewHolder(itemView) {
    val gameNameTextView: TextView = itemView.findViewById(R.id.gameNameTextView)
    val gameResultTextView: TextView = itemView.findViewById(R.id.gameResultTextView)
    val gameResult: TextView = itemView.findViewById(R.id.gameResult)
    lateinit var playerNames: List<Player>

    init {
        gameNameTextView.setOnClickListener {
            if (playerNames.isNotEmpty()) {
                listener.onPlayerClick(playerNames[0])
            }
        }
        gameResultTextView.setOnClickListener {
            if (playerNames.size > 1) {
                listener.onPlayerClick(playerNames[1])
            }
        }
    }
}