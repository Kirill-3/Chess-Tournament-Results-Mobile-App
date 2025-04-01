package com.example.test.main.tournamentDetails

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.main.dataAndAPI.Game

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

        val matchResult = Regex("^(.*) - (.*)$").find(currentGame.name)

        val player1Full = matchResult?.groupValues?.getOrNull(1)?.trim() ?: "Unknown"
        val player2Full = matchResult?.groupValues?.getOrNull(2)?.trim() ?: "Unknown"

        holder.gameNameTextView.text = player1Full
        holder.gameResultTextView.text = player2Full
        holder.playerNames = currentGame.players
        holder.gameResult.text = currentGame.status
    }


    override fun getItemCount(): Int {
        return gameList.size
    }
}