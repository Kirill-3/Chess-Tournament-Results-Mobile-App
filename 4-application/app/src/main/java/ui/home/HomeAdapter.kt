package com.example.test.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.ui.notifications.TournamentInfo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HomeAdapter(
    private var dataSet: List<Any>, // Now can hold headers and TournamentInfo
    private val listener: OnItemClickListener,
    private val updateLastUpdatedTextView: (TextView) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    interface OnItemClickListener {
        fun onItemClick(tournament: TournamentInfo)
    }

    companion object {
        private const val VIEW_TYPE_HEADER = 0
        private const val VIEW_TYPE_ITEM = 1
    }

    class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titleTextView: TextView = view.findViewById(R.id.tournamentsTitleTextView)
        val lastUpdatedTextView: TextView = view.findViewById(R.id.lastUpdatedTextView)
    }

    class ItemViewHolder(
        view: View,
        private val listener: OnItemClickListener,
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
                    val item = adapter.dataSet[position]
                    if (item is TournamentInfo) {
                        listener.onItemClick(item)
                    }
                }
            }
        }
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_HEADER -> {
                val view = LayoutInflater.from(viewGroup.context)
                    .inflate(R.layout.header_view, viewGroup, false)
                HeaderViewHolder(view)
            }
            VIEW_TYPE_ITEM -> {
                val view = LayoutInflater.from(viewGroup.context)
                    .inflate(R.layout.item_view, viewGroup, false)
                ItemViewHolder(view, listener, this)
            }
            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder.itemViewType) {
            VIEW_TYPE_HEADER -> {
                val headerHolder = holder as HeaderViewHolder
                headerHolder.titleTextView.text = "List of Active Chess Tournaments"
                updateLastUpdatedTextView(headerHolder.lastUpdatedTextView)
            }
            VIEW_TYPE_ITEM -> {
                val itemHolder = holder as ItemViewHolder
                val tournament = dataSet[position] as TournamentInfo
                itemHolder.textViewName.text = tournament.name
                itemHolder.textViewLocation.text = tournament.location
                itemHolder.textViewDates.text = formatDates(tournament.dates)
            }
        }
    }

    override fun getItemViewType(position: Int): Int {
        return if (position == 0) {
            VIEW_TYPE_HEADER
        } else {
            VIEW_TYPE_ITEM
        }
    }

    override fun getItemCount() = dataSet.size

    fun updateData(newData: List<TournamentInfo>) {
        val listWithHeader = mutableListOf<Any>()
        listWithHeader.add(Any())
        listWithHeader.addAll(newData)
        dataSet = listWithHeader
        notifyDataSetChanged()
    }

    private fun formatDates(dates: List<Long>): String {
        if (dates.isEmpty()) {
            return "No dates available"
        }
        val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        val startDate = Date(dates.min())
        val endDate = Date(dates.max())
        val startDateFormat = formatter.format(startDate)
        val endDateFormat = formatter.format(endDate)
        return "$startDateFormat - $endDateFormat"
    }
}