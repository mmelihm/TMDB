package com.example.tmdb.ui.screen.trailer

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb.data.Trailer
import com.example.tmdb.service.MoviTvTrailerAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MoviTvTrailerViewModel @Inject constructor(private val movieTvTrailerAPI: MoviTvTrailerAPI): ViewModel() {
    var movieTvTrailer = mutableStateOf<List<Trailer>>(emptyList())

    fun fetchMovieTvTrailer(id: Int, isMovie: Boolean) {
        viewModelScope.launch {
            try {
                val result = if (isMovie) {
                    movieTvTrailerAPI.getMovieTrailer(id)
                } else {
                    movieTvTrailerAPI.getTvTrailer(id)
                }
                val filteredResults = result.results.filter {
                    it.site == "YouTube" && it.type == "Trailer"  && it.official
                }
                if (filteredResults.isNotEmpty()) {
                    movieTvTrailer.value = filteredResults
                } else {
                    val anyYoutubeVideo = result.results.firstOrNull { it.site == "YouTube" }
                    if (anyYoutubeVideo != null) {
                        movieTvTrailer.value = listOf(anyYoutubeVideo)
                    } else {
                        movieTvTrailer.value = emptyList()
                    }
                }

            } catch (e: Exception) {
                movieTvTrailer.value = emptyList()
            }
        }
    }
}