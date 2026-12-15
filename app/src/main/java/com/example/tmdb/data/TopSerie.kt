package com.example.tmdb.data

data class TopSerie(
    val page: Int,
    val results: List<TopSeries>,
    val total_pages: Int,
    val total_results: Int
)
data class TopSeries(
    val id: Int,
    val overview: String,
    val poster_path: String,
    val first_air_date: String?,
    val name: String?
)