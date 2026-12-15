package com.example.tmdb.data

class OfflineUserRepository(private val userDao: UserDao): UserRepository {

    override suspend fun insertUser(user: User) = userDao.insertUser(user)

    override suspend fun deleteUser(user: User) = userDao.deleteUser(user)
}