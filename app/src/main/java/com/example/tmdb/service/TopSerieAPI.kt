package com.example.tmdb.service

import com.example.tmdb.data.TopSerie
import retrofit2.http.GET
import retrofit2.http.Query

interface TopSerieAPI {

    @GET("3/tv/top_rated")
    suspend fun getDataSerie(
        @Query("page") page: Int
    ) : TopSerie
}