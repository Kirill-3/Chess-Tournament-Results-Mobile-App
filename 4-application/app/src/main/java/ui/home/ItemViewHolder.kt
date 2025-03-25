package com.example.test.ui.home

import android.view.View
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.TournamentInfo

class ItemViewHolder(
    view: View,
    private val listener: HomeAdapter.OnItemClickListener,
    private val adapter: HomeAdapter
) : RecyclerView.ViewHolder(view) {
    val textViewName: TextView = view.findViewById(R.id.item_text_view_name)
    val textViewLocation: TextView = view.findViewById(R.id.item_text_view_location)
    val textViewDates: TextView = view.findViewById(R.id.item_text_view_dates)
    val cardView: CardView = view.findViewById(R.id.card_view)

    init {
        cardView.setOnClickListener {
            val position = adapterPosition
            if (position != RecyclerView.NO_POSITION) {
                val item = adapter.getItem(position)
                if (item is TournamentInfo) {
                    listener.onItemClick(item)
                }
            }
        }
    }
}