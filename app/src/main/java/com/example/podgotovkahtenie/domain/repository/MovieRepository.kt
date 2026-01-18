package com.example.podgotovkahtenie.domain.repository

import com.example.podgotovkahtenie.domain.model.Movie

interface MovieRepository {
    suspend fun getMovies():List<Movie>
}