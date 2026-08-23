package com.example.paginglibrary2.data.local.repository

import androidx.paging.LoadType
import androidx.paging.PagingSource
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity
import com.example.paginglibrary2.data.local.entity.RemoteKeysEntity
import com.example.paginglibrary2.data.local.entity.SearchEntity
import com.example.paginglibrary2.data.remote.model.MovieSearchDTO

interface MovieLocalRepository {
    suspend fun getRemoteKeys(imdbID : String) : RemoteKeysEntity

    suspend fun loadSearchResults(
        searchResponse: MovieSearchDTO,
        loadType: LoadType,
        prevKey: Int?,
        nextKey: Int?
    )

    fun getMovieSearchList() : PagingSource<Int, SearchEntity>

    fun getMovieDetailEntity(imdbID: String) : MovieDetailEntity?

    suspend fun addMovieDetailEntity(movieDetailEntity: MovieDetailEntity)
}