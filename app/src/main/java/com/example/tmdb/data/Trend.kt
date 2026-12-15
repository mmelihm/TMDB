package com.example.tmdb.data

data class Trend(
    val page: Int,
    val results: List<Trends>,
    val total_pages: Int,
    val total_results: Int
)
data class Trends(
    val id: Int,
    val overview: String,
    val poster_path: String,
    val first_air_date: String?,
    val release_date: String?,
    val name: String?,
    val title: String?,
    val media_type: String
)