package com.example.tmdb.data

data class SerieFilter(
    val page: Int,
    val results: List<SerieFilters>,
    val total_pages: Int,
    val total_results: Int
)
data class SerieFilters(
    val genre_ids: List<Int>,
    val id: Int,
    val overview: String,
    val poster_path: String,
    val first_air_date: String?,
    val name: String?
)