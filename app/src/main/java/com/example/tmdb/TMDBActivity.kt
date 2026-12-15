package com.example.tmdb

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tmdb.data.AppDatabase
import com.example.tmdb.service.GetMovieTvAPI
import com.example.tmdb.ui.screen.HomeScreen
import com.example.tmdb.ui.screen.movietv.MovieTvDetailRoute
import com.example.tmdb.ui.screen.movietv.MovieTvDetailScreen
import com.example.tmdb.ui.screen.SplashScreen
import com.example.tmdb.ui.screen.sign.LoginScreen
import com.example.tmdb.ui.screen.movie.MoviesScreen
import com.example.tmdb.ui.screen.mylist.MyListScreen
import com.example.tmdb.ui.screen.sign.RegisterScreen
import com.example.tmdb.ui.screen.search.SearchScreen
import com.example.tmdb.ui.screen.serie.SeriesScreen
import com.example.tmdb.ui.theme.TMDBTheme
import com.example.tmdb.ui.screen.movie.MovieFilterViewModel
import com.example.tmdb.ui.screen.mylist.MyListViewModel
import com.example.tmdb.ui.screen.movie.PopularMovieViewModel
import com.example.tmdb.ui.screen.serie.PopulerSerieViewModel
import com.example.tmdb.ui.screen.search.SearchViewModel
import com.example.tmdb.ui.screen.serie.SerieFilterViewModel
import com.example.tmdb.ui.screen.movie.TopMovieViewModel
import com.example.tmdb.ui.screen.movietv.MovieTvViewModel
import com.example.tmdb.ui.screen.serie.TopSerieViewModel
import com.example.tmdb.ui.screen.search.TrendViewModel
import com.example.tmdb.ui.screen.sign.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.HiltAndroidApp

@AndroidEntryPoint
class TMDBActivity : ComponentActivity() {
    @SuppressLint("RememberReturnType")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TMDBTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "splashscreen") {
                    composable("splashscreen") { SplashScreen(navController) }
                    composable("loginscreen") { LoginScreen(navController) }
                    composable("registerscreen") { RegisterScreen(navController) }
                    composable("homescreen") { HomeScreen(navController) }
                    composable("moviesscreen") { MoviesScreen(navController) }
                    composable("seriesscreen") { SeriesScreen(navController) }
                    composable("mylistscreen") { MyListScreen(navController) }
                    composable("searchscreen") { SearchScreen(navController) }
                    composable(
                        route = MovieTvDetailRoute.pattern,
                        arguments = listOf(
                            navArgument("id") { type = NavType.IntType },
                            navArgument("isMovie") { type = NavType.BoolType }
                        )
                    ) { backStackEntry ->
                        val arguments = requireNotNull(backStackEntry.arguments)
                        MovieTvDetailScreen(
                            navController = navController,
                            id = arguments.getInt("id"),
                            isMovie = arguments.getBoolean("isMovie")
                        )
                    }
                }
            }
        }
    }
}
