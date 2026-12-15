package com.example.tmdb.di

import android.content.Context
import androidx.room.Room
import com.example.tmdb.data.AppDatabase
import com.example.tmdb.data.MyListDao
import com.example.tmdb.data.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "tmdb_database"
        ).build()
    }

    @Provides
    fun provideMyListDao(database: AppDatabase): MyListDao {
        return database.MyListDao()
    }

    @Provides
    fun provideUserDao(database: AppDatabase): UserDao {
        return database.userDao()
    }
}
