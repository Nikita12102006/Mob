package com.example.podgotovkahtenie.domain.model

import android.icu.text.CaseMap

data class Movie(
    val id: String,
    val title: String,
    val description: String,
    val ratingKinoPoisk: Double,
    val ratingIMDB: Double,
    val genre: String,
    val country: String,
    val director: String
)