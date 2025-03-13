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

class MyAdapter(private var dataSet: List<TournamentInfo>) :
    RecyclerView.Adapter<MyAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val textViewName: TextView = view.findViewById(R.id.item_text_view_name)
        val textViewLocation: TextView = view.findViewById(R.id.item_text_view_location)
        val textViewDates: TextView = view.findViewById(R.id.item_text_view_dates)
    }

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(viewGroup.context)
            .inflate(R.layout.item_view, viewGroup, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        val tournament = dataSet[position]
        viewHolder.textViewName.text = tournament.name
        viewHolder.textViewLocation.text = tournament.location
        viewHolder.textViewDates.text = formatDates(tournament.dates)
    }

    override fun getItemCount() = dataSet.size

    fun updateData(newData: List<TournamentInfo>) {
        dataSet = newData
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