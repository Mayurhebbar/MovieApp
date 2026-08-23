package com.example.paginglibrary2.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.paginglibrary2.data.local.dao.MovieDetailDao
import com.example.paginglibrary2.data.local.dao.MovieSearchDao
import com.example.paginglibrary2.data.local.dao.RemoteKeysDao
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity
import com.example.paginglibrary2.data.local.entity.RemoteKeysEntity
import com.example.paginglibrary2.data.local.entity.SearchEntity
import com.example.paginglibrary2.utils.Converters

@Database(
    entities = [MovieDetailEntity::class, SearchEntity::class, RemoteKeysEntity::class],
    version = 1
)
@TypeConverters(Converters::class)
abstract class MovieDataBase : RoomDatabase() {

    abstract fun getMovieSearchDao() : MovieSearchDao

    abstract fun getRemoteKeysDao() : RemoteKeysDao
    abstract fun getMovieDetail() : MovieDetailDao
}