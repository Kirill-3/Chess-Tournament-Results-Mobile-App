package com.example.test.ui.tournamentDetails

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.Game
import com.example.test.ui.notifications.RoundInfo

class RoundAdapter(
    private var roundList: List<RoundInfo>,
    private val listener: OnRoundClickListener,
    private val gameMap: Map<String, List<Game>>
) : RecyclerView.Adapter<RoundAdapter.RoundViewHolder>() {

    interface OnRoundClickListener {
        fun onRoundClick(round: RoundInfo)
    }

    class RoundViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val roundButton: Button = itemView.findViewById(R.id.roundButton)
        val gamesRecyclerView: RecyclerView = itemView.findViewById(R.id.gamesRecyclerView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoundViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_round, parent, false)
        return RoundViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RoundViewHolder, position: Int) {
        val currentRound = roundList[position]
        holder.roundButton.text = currentRound.name

        val gameAdapter = GameAdapter(gameMap[currentRound.id] ?: emptyList())
        holder.gamesRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = gameAdapter
        }

        holder.roundButton.setOnClickListener {
            listener.onRoundClick(currentRound)

            /*
            Toggle mechanism:
            If the games list is hidden (View.GONE), then show it (View.VISIBLE).
            If the games list is visible (View.VISIBLE), then hide it (View.GONE).
            */
            if (holder.gamesRecyclerView.visibility == View.GONE) {
                holder.gamesRecyclerView.visibility = View.VISIBLE
            } else {
                holder.gamesRecyclerView.visibility = View.GONE
            }
        }
    }

    override fun getItemCount(): Int {
        return roundList.size
    }

    fun updateData(newRounds: List<RoundInfo>) {
        roundList = newRounds
        notifyDataSetChanged()
    }
}