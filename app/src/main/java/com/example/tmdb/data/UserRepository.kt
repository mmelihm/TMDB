package com.example.tmdb.data

interface UserRepository {
    suspend fun insertUser(user: User): Long

    suspend fun deleteUser(user: User)
}