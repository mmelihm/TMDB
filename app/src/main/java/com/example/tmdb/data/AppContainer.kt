package com.example.tmdb.data

import android.content.Context

interface AppContainer {
    val userRepository: UserRepository
    val MyListRepository: MyListRepository
}

class AppDataContainer(private val context: Context): AppContainer{
    override val userRepository: UserRepository by lazy {
        OfflineUserRepository(AppDatabase.Companion.getDatabase(context).userDao())
    }
    override val MyListRepository: MyListRepository by lazy {
        OfflineMyListRepository(AppDatabase.Companion.getDatabase(context).MyListDao())
    }
}