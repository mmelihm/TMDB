package com.example.tmdb.ui.screen

import com.example.tmdb.BuildConfig
import com.example.tmdb.service.GetMovieTvAPI
import com.example.tmdb.service.MoviTvTrailerAPI
import com.example.tmdb.service.MovieFilterAPI
import com.example.tmdb.service.MovieTvPlatformAPI
import com.example.tmdb.service.MovieTvSimilarAPI
import com.example.tmdb.service.PopularMovieAPI
import com.example.tmdb.service.PopulerSerieAPI
import com.example.tmdb.service.SearchAPI
import com.example.tmdb.service.SerieFilterAPI
import com.example.tmdb.service.TopMovieAPI
import com.example.tmdb.service.TopSerieAPI
import com.example.tmdb.service.TrendAPI
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RetrofitInstance {
    private const val BASE_URL = "https://api.themoviedb.org/"

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor { chain ->
                val original = chain.request()
                val originalUrl = original.url
                val newUrl = originalUrl.newBuilder().apply {
                    val apiKey = BuildConfig.TMDB_API_KEY
                    if (apiKey.isNotBlank() && originalUrl.queryParameter("api_key") == null) {
                        addQueryParameter("api_key", apiKey)
                    }
                }.build()
                chain.proceed(original.newBuilder().url(newUrl).build())
            }
            .build()
    }

    @Provides
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideMovieFilterAPI(retrofit: Retrofit): MovieFilterAPI {
        return retrofit.create(MovieFilterAPI::class.java)
    }

    @Provides
    @Singleton
    fun provideGetMovieTvAPI(retrofit: Retrofit): GetMovieTvAPI {
        return retrofit.create(GetMovieTvAPI::class.java)
    }

    @Provides
    @Singleton
    fun providePopulerSerieAPI(retrofit: Retrofit): PopulerSerieAPI {
        return retrofit.create(PopulerSerieAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideSearchAPI(retrofit: Retrofit): SearchAPI {
        return retrofit.create(SearchAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideSerieFilterAPI(retrofit: Retrofit): SerieFilterAPI {
        return retrofit.create(SerieFilterAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideTopMovieAPI(retrofit: Retrofit): TopMovieAPI {
        return retrofit.create(TopMovieAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideTopSerieAPI(retrofit: Retrofit): TopSerieAPI {
        return retrofit.create(TopSerieAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideTrendAPI(retrofit: Retrofit): TrendAPI {
        return retrofit.create(TrendAPI::class.java)
    }
    @Provides
    @Singleton
    fun providePopularMovieAPI(retrofit: Retrofit): PopularMovieAPI {
        return retrofit.create(PopularMovieAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideMovieTvSimilarAPI(retrofit: Retrofit): MovieTvSimilarAPI {
        return  retrofit.create(MovieTvSimilarAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideMovieTvPlatformAPI(retrofit: Retrofit): MovieTvPlatformAPI {
        return retrofit.create(MovieTvPlatformAPI::class.java)
    }
    @Provides
    @Singleton
    fun provideMoviTvTrailerAPI(retrofit: Retrofit): MoviTvTrailerAPI {
        return retrofit.create(MoviTvTrailerAPI::class.java)
    }
}