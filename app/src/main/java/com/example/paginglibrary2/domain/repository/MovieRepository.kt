package com.example.paginglibrary2.domain.repository

import androidx.paging.PagingData
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity
import com.example.paginglibrary2.data.local.entity.SearchEntity
import kotlinx.coroutines.flow.Flow

interface MovieRepository {

    fun getMovieSearchList(
        query: String
    ): Flow<PagingData<SearchEntity>>

    suspend fun getMovieDetail(imdbID: String) : MovieDetailEntity?
}