package com.example.paginglibrary2.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy.Companion.REPLACE
import androidx.room.Query
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity

@Dao
interface MovieDetailDao {

    @Insert(onConflict = REPLACE)
    suspend fun addMovieDetail(movieDetailEntity: MovieDetailEntity)

    @Query("DELETE FROM movie_detail")
    suspend fun deleteMovieDetail()

    @Query("SELECT * FROM movie_detail WHERE imdbID = :imdbID")
    fun getMovieDetail(imdbID : String) : MovieDetailEntity?
}