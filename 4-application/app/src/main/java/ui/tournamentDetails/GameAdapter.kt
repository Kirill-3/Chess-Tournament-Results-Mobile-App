package com.example.test.ui.tournamentDetails

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.Game

/**
 * Adapter class for displaying a list of games in a RecyclerView.
 *
 * @property gameList The list of games to display.
 * @property listener The listener for handling player click events.
 **/
class GameAdapter(
    private var gameList: List<Game>,
    private val listener: OnPlayerClickListener
) :
    RecyclerView.Adapter<GameViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return GameViewHolder(itemView, listener)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val currentGame = gameList[position]
        val parts = currentGame.name.split("-")

        val player1 = parts.getOrNull(0)?.trim()?.split(" ")?.joinToString(" ") ?: ""
        val player2 = parts.getOrNull(1)?.trim()?.split(" ")?.joinToString(" ") ?: ""

        holder.gameNameTextView.text = player1
        holder.gameResultTextView.text = player2
        holder.playerNames = currentGame.players
        holder.gameResult.text = currentGame.status
    }

    override fun getItemCount(): Int {
        return gameList.size
    }
}