package com.example.paginglibrary2.data.local.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.example.paginglibrary2.data.local.entity.SearchEntity

@Dao
interface MovieSearchDao {

    @Insert(onConflict = REPLACE)
    suspend fun addMovieSearchList(searchList: List<SearchEntity>)

    @Query("DELETE FROM movie_search")
    suspend fun deleteMovieSearchList()

    @Query("SELECT * FROM movie_search")
    fun getMovieSearch() : PagingSource<Int, SearchEntity>
}