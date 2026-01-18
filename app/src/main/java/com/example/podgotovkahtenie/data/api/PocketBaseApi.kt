package com.example.podgotovkahtenie.data.api

import retrofit2.http.GET

interface PocketBaseApi{
    @GET("api/collections/movies/records")
    suspend fun getMovies(): MovieResponce
}


