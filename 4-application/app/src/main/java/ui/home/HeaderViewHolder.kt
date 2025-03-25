package com.example.test.ui.home

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R

class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val titleTextView: TextView = view.findViewById(R.id.tournamentsTitleTextView)
    val lastUpdatedTextView: TextView = view.findViewById(R.id.lastUpdatedTextView)
}