package com.example.tmdb.service

import com.example.tmdb.data.Trend
import retrofit2.http.GET
import retrofit2.http.Query

interface TrendAPI {

    @GET("3/trending/all/day")
    suspend fun getTrend(
        @Query("page") page: Int
    ): Trend
}