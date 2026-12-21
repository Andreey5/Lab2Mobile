package com.trefilov.lab2mobile.ui

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.trefilov.lab2mobile.R
import com.trefilov.lab2mobile.data.ArtworkSource

class MainActivity : AppCompatActivity() {

    private val artworks = ArtworkSource.artworks
    private var currentIndex = 0

    private lateinit var artworkImage: ImageView
    private lateinit var titleText: TextView
    private lateinit var artistText: TextView
    private lateinit var previousButton: Button
    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        artworkImage = findViewById(R.id.artwork_image)
        titleText = findViewById(R.id.artwork_title)
        artistText = findViewById(R.id.artwork_artist)
        previousButton = findViewById(R.id.button_previous)
        nextButton = findViewById(R.id.button_next)

        currentIndex = (savedInstanceState?.getInt(KEY_INDEX) ?: 0)
            .coerceIn(0, artworks.lastIndex)

        previousButton.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                showArtwork()
            }
        }
        nextButton.setOnClickListener {
            if (currentIndex < artworks.lastIndex) {
                currentIndex++
                showArtwork()
            }
        }

        showArtwork()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_INDEX, currentIndex)
    }

    private fun showArtwork() {
        val artwork = artworks[currentIndex]
        artworkImage.setImageResource(artwork.imageRes)
        artworkImage.contentDescription = getString(artwork.descriptionRes)
        titleText.setText(artwork.titleRes)
        artistText.text = getString(
            R.string.artist_format,
            getString(artwork.artistRes),
            artwork.year
        )
        previousButton.isEnabled = currentIndex > 0
        nextButton.isEnabled = currentIndex < artworks.lastIndex
    }

    private companion object {
        const val KEY_INDEX = "current_index"
    }
}
