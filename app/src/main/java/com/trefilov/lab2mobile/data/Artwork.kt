package com.trefilov.lab2mobile.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Artwork(
    @DrawableRes val imageRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val artistRes: Int,
    val year: Int,
    @StringRes val descriptionRes: Int
)
