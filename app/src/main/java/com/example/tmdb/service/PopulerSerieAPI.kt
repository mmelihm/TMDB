package com.example.tmdb.service

import com.example.tmdb.data.PopularSerie
import retrofit2.http.GET
import retrofit2.http.Query

interface PopulerSerieAPI {

    @GET("3/tv/popular")
    suspend fun getDataSerie(
        @Query("page") page : Int
    ) : PopularSerie
}