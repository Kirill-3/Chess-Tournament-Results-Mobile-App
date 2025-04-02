package com.example.test.main.tournamentDetails

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mob_dev_portfolio.R
import com.example.test.main.dataAndAPI.Player

/**
 * Activity that displays detailed information about a chess player.
 **/
class PlayerDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player_details)

        val backButton = findViewById<ImageView>(R.id.backButton)
        backButton.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }


        val player = intent.getParcelableExtra<Player>("player")

        val playerNameTextView = findViewById<TextView>(R.id.playerNameTextView)
        val playerFideRatingTextView = findViewById<TextView>(R.id.playerFideRatingTextView)
        val playerFederationTextView = findViewById<TextView>(R.id.playerFederationTextView)
        val playerTitleTextView = findViewById<TextView>(R.id.playerTitleTextView)

        if (player != null) {
            playerNameTextView.text = player.name ?: "Unknown"
            playerFideRatingTextView.text = "FIDE Rating: ${player.rating ?: "Unknown"}"
            playerFederationTextView.text = "Federation: ${player.fed ?: "Unknown" }"
            playerTitleTextView.text = "Title: ${player.title ?: "Untitled"}"
        }
    }
}
