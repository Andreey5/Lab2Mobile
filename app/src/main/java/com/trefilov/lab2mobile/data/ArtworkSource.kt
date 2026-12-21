package com.trefilov.lab2mobile.data

import com.trefilov.lab2mobile.R

object ArtworkSource {

    val artworks: List<Artwork> = listOf(
        Artwork(
            imageRes = R.drawable.art_1,
            titleRes = R.string.art_1_title,
            artistRes = R.string.artist_sample,
            year = 2025,
            descriptionRes = R.string.art_1_description
        ),
        Artwork(
            imageRes = R.drawable.art_2,
            titleRes = R.string.art_2_title,
            artistRes = R.string.artist_sample,
            year = 2025,
            descriptionRes = R.string.art_2_description
        ),
        Artwork(
            imageRes = R.drawable.art_3,
            titleRes = R.string.art_3_title,
            artistRes = R.string.artist_sample,
            year = 2025,
            descriptionRes = R.string.art_3_description
        ),
        Artwork(
            imageRes = R.drawable.art_4,
            titleRes = R.string.art_4_title,
            artistRes = R.string.artist_sample,
            year = 2025,
            descriptionRes = R.string.art_4_description
        )
    )
}
