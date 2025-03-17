package com.example.test.ui.tournamentDetails

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.Game

class GameAdapter(private var gameList: List<Game>) :
    RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    class GameViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val gameNameTextView: TextView = itemView.findViewById(R.id.gameNameTextView)
        val gameResultTextView: TextView = itemView.findViewById(R.id.gameResultTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return GameViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val currentGame = gameList[position]
        holder.gameNameTextView.text = currentGame.name
        holder.gameResultTextView.text = "Result: ${currentGame.status}"
    }

    override fun getItemCount(): Int {
        return gameList.size
    }
    fun updateData(newGames: List<Game>) {
        gameList = newGames
        notifyDataSetChanged()
    }
}