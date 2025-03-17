package com.example.test.ui.tournamentDetails

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.RoundInfo

class RoundAdapter(
    private var roundList: List<RoundInfo>,
    private val listener: OnRoundClickListener
) : RecyclerView.Adapter<RoundAdapter.RoundViewHolder>() {

    interface OnRoundClickListener {
        fun onRoundClick(round: RoundInfo)
    }

    class RoundViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val roundButton: Button = itemView.findViewById(R.id.roundButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoundViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_round, parent, false)
        return RoundViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: RoundViewHolder, position: Int) {
        val currentRound = roundList[position]
        holder.roundButton.text = currentRound.name
        holder.roundButton.setOnClickListener {
            listener.onRoundClick(currentRound)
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