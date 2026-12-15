package com.example.tmdb.data

data class PopularSerie(
    val page: Int,
    val results: List<PopularSeries>,
    val total_pages: Int,
    val total_results: Int
)
data class PopularSeries(
    val id: Int,
    val overview: String,
    val poster_path: String,
    val first_air_date: String?,
    val name: String?
)