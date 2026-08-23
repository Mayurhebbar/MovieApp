package com.example.paginglibrary2.domain

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity
import com.example.paginglibrary2.data.local.repository.MovieLocalRepository
import com.example.paginglibrary2.data.remote.MovieRemoteMediator
import com.example.paginglibrary2.data.remote.repository.MovieRemoteRepository
import com.example.paginglibrary2.domain.mappers.toDomain
import com.example.paginglibrary2.domain.mappers.toEntity
import com.example.paginglibrary2.domain.repository.MovieRepository
import com.example.paginglibrary2.utils.Constants.PAGE_SIZE
import javax.inject.Inject

class MovieDataRepository @Inject constructor(
    val movieRemoteRepository: MovieRemoteRepository,
    val movieLocalRepository: MovieLocalRepository
) : MovieRepository {

    @OptIn(ExperimentalPagingApi::class)
     override fun getMovieSearchList(query: String) = Pager(
        config = PagingConfig(
            pageSize = PAGE_SIZE,
            maxSize = 100,
            prefetchDistance = 2,
            initialLoadSize = PAGE_SIZE
        ),
        remoteMediator = MovieRemoteMediator(movieRemoteRepository = movieRemoteRepository,
            movieLocalRepository = movieLocalRepository, query = query),
        pagingSourceFactory =  { movieLocalRepository.getMovieSearchList() }
    ).flow

    override suspend fun getMovieDetail(imdbID: String) : MovieDetailEntity? {
        return try {
            val movieDetailDTO = movieRemoteRepository.getMovieDetails(imdbID = imdbID)
            movieLocalRepository.addMovieDetailEntity(movieDetailDTO.toDomain().toEntity())
            movieLocalRepository.getMovieDetailEntity(imdbID)
        } catch (exception : Exception){
            Log.d("MovieDataRepository","Error fetching movie details: ${exception.message}")
            movieLocalRepository.getMovieDetailEntity(imdbID)
        }
    }
}