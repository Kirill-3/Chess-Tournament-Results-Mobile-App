package com.example.test.main.home

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R
import com.example.test.main.dataAndAPI.TournamentInfo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Adapter for displaying a list of tournaments in a RecyclerView.
 *
 * This adapter supports filtering, headers, and click handling for tournament items.
 *
 * @property originalDataSet The original list of tournaments before filtering.
 * @property filteredDataSet The filtered list of tournaments.
 * @property listener The click listener for handling item selections.
 * @property updateLastUpdatedTextView A function to update the last updated timestamp in the header.
 **/
class HomeAdapter(
    private var originalDataSet: List<TournamentInfo>,
    private var filteredDataSet: List<Any>,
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

    var searchQuery: String = ""
        set(value) {
            field = value
            filter()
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
                    .inflate(R.layout.item_home, viewGroup, false)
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
                val tournament = filteredDataSet[position] as TournamentInfo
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

    override fun getItemCount() = filteredDataSet.size
    fun getItem(position: Int): Any {
        return filteredDataSet[position]
    }
    fun updateData(newData: List<TournamentInfo>) {
        originalDataSet = newData
        filter()
    }

    private fun filter() {
        val newList: MutableList<Any> = mutableListOf()
        newList.add(Any())

        if (searchQuery.isEmpty()) {
            newList.addAll(originalDataSet)
        } else {
            newList.addAll(originalDataSet.filter { tournament ->
                tournament.name.contains(searchQuery, ignoreCase = true) ||
                        tournament.location.contains(searchQuery, ignoreCase = true)
            })
        }

        filteredDataSet = newList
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