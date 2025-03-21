package com.example.test.ui.tournamentDetails

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.Game
import com.example.test.ui.notifications.RoundInfo
import com.example.test.ui.notifications.TourActive

class RoundAdapter(
    private var roundList: List<RoundInfo>,
    private val listener: OnRoundClickListener,
    private val gameMap: Map<String, List<Game>>,
    private var tour: TourActive?,
    private val sendTextView: (TextView) -> Unit

) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VIEW_TYPE_TOURNAMENT_DETAILS = 0
        private const val VIEW_TYPE_ROUND = 1
    }

    interface OnRoundClickListener {
        fun onRoundClick(round: RoundInfo)
    }

    class RoundViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val roundButton: Button = itemView.findViewById(R.id.roundButton)
        val gamesRecyclerView: RecyclerView = itemView.findViewById(R.id.gamesRecyclerView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_TOURNAMENT_DETAILS -> {
                val itemView = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_tournament_details, parent, false)
                TournamentDetailsViewHolder(itemView)
            }

            VIEW_TYPE_ROUND -> {
                val itemView = LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_round, parent, false)
                RoundViewHolder(itemView)
            }

            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder.itemViewType) {
            VIEW_TYPE_TOURNAMENT_DETAILS -> {
                val tournamentDetailsViewHolder = holder as TournamentDetailsViewHolder
                tour?.let { tournamentDetailsViewHolder.bind(it) }
                sendTextView(tournamentDetailsViewHolder.lastUpdatedTextView)
            }

            VIEW_TYPE_ROUND -> {
                val roundViewHolder = holder as RoundViewHolder
                val currentRound = roundList[position - 1]
                roundViewHolder.roundButton.text = currentRound.name

                val gameAdapter = GameAdapter(gameMap[currentRound.id] ?: emptyList())
                roundViewHolder.gamesRecyclerView.apply {
                    layoutManager = LinearLayoutManager(context)
                    adapter = gameAdapter
                }

                roundViewHolder.roundButton.setOnClickListener {
                    listener.onRoundClick(currentRound)

                                /*
                                Toggle mechanism:
                                If the games list is hidden (View.GONE), then show it (View.VISIBLE).
                                If the games list is visible (View.VISIBLE), then hide it (View.GONE).
                                */
                    if (roundViewHolder.gamesRecyclerView.visibility == View.GONE) {
                        roundViewHolder.gamesRecyclerView.visibility = View.VISIBLE
                    } else {
                        roundViewHolder.gamesRecyclerView.visibility = View.GONE
                    }
                }
            }
        }
    }

    override fun getItemCount(): Int {
        // +1 for the tournament details header
        return roundList.size + 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) {
            VIEW_TYPE_TOURNAMENT_DETAILS
        } else {
            VIEW_TYPE_ROUND
        }
    }
    fun updateData(newRounds: List<RoundInfo>) {
        roundList = newRounds
        notifyDataSetChanged()
    }
    fun updateTour(newTour: TourActive){
        tour = newTour
        notifyItemChanged(0)
    }
}