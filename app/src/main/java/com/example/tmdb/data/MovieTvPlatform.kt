package com.example.tmdb.data

import com.google.gson.annotations.SerializedName

data class MovieTvPlatform(
    val id: Int,
    @SerializedName("results")
    val results: Results?
)
data class Results(
    @SerializedName("TR",["TC"])
    val TR: Language?
)
data class Language(
    val link: String?,
    val flatrate: List<Flatrate>?
)
data class Flatrate(
    @SerializedName("logo_path")
    val logo_path: String,
    @SerializedName("provider_name")
    val provider_name: String
)