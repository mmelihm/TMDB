package com.example.tmdb.ui.screen.platform

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tmdb.data.Flatrate
import com.example.tmdb.service.MovieTvPlatformAPI
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieTvPlatformViewModel @Inject constructor(private val movieTvPlatformAPI: MovieTvPlatformAPI): ViewModel(){
    val movieTvPlatform = mutableStateOf<List<Flatrate>>(emptyList())
    fun fetchMovieTvPlatform(id: Int, isMovie: Boolean) {
        viewModelScope.launch {
            try {
                val result = if (isMovie) {
                    movieTvPlatformAPI.getMoviePlatform(id)
                } else {
                    movieTvPlatformAPI.getTvPlatform(id)
                }
                movieTvPlatform.value = result.results?.TR?.flatrate ?: emptyList()
            } catch (e: Exception) {
                movieTvPlatform.value = emptyList()
            }
        }
    }
}