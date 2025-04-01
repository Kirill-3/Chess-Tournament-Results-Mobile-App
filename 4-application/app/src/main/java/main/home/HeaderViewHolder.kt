package com.example.test.main.home

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.mob_dev_portfolio.R

/**
 * ViewHolder for displaying a header in a RecyclerView.
 *
 * This ViewHolder holds references to a title and a last updated timestamp.
 *
 * @param view The view that represents the header item in the RecyclerView.
 *
 **/
class HeaderViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    val titleTextView: TextView = view.findViewById(R.id.tournamentsTitleTextView)
    val lastUpdatedTextView: TextView = view.findViewById(R.id.lastUpdatedTextView)
}