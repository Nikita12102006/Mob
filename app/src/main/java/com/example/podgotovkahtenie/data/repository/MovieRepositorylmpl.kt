package com.example.podgotovkahtenie.data.repository

import com.example.podgotovkahtenie.data.api.RetrofitClient
import com.example.podgotovkahtenie.domain.model.Movie
import com.example.podgotovkahtenie.domain.repository.MovieRepository


class MovieRepositorylmpl : MovieRepository{
    override suspend fun getMovies():List<Movie>{
        return RetrofitClient.api.getMovies().items
    }
}