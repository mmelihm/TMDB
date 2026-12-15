package com.example.tmdb.data

class OfflineMyListRepository(private val MyListDao: MyListDao): MyListRepository {
    override suspend fun insertList(myList: MyList) = MyListDao.insertList(myList)
}
