package com.example.paginglibrary2.data.local.repository

import androidx.paging.LoadType
import androidx.paging.PagingSource
import androidx.room.withTransaction
import com.example.paginglibrary2.data.local.db.MovieDataBase
import com.example.paginglibrary2.data.local.entity.MovieDetailEntity
import com.example.paginglibrary2.data.local.entity.RemoteKeysEntity
import com.example.paginglibrary2.data.local.entity.SearchEntity
import com.example.paginglibrary2.data.remote.model.MovieSearchDTO
import com.example.paginglibrary2.domain.mappers.toEntity
import javax.inject.Inject

class MovieLocalDataSource @Inject constructor(val movieDataBase: MovieDataBase) : MovieLocalRepository {

    override suspend fun getRemoteKeys(imdbID : String) : RemoteKeysEntity {
        return movieDataBase.getRemoteKeysDao().getRemoteKeys(imdbID)
    }

    override suspend fun loadSearchResults(
        searchResponse: MovieSearchDTO,
        loadType: LoadType,
        prevKey: Int?,
        nextKey: Int?
    ) {
        val movieSearchDao = movieDataBase.getMovieSearchDao()
        val remoteKeysDao = movieDataBase.getRemoteKeysDao()
        movieDataBase.withTransaction {
            if(loadType == LoadType.REFRESH){
                movieSearchDao.deleteMovieSearchList()
                remoteKeysDao.deleteRemoteKeys()
            }

            searchResponse.Search?.let {
                val searchEntity = it.map { it.toEntity() }
                movieSearchDao.addMovieSearchList(searchEntity)
                val remoteKeysEntity = it.map {
                    RemoteKeysEntity(
                        imdbID = it.imdbID,
                        prevKey = prevKey,
                        nextKey = nextKey
                    )
                }
                remoteKeysDao.addRemoteKeys(remoteKeysEntity)
            }

        }
    }

    override fun getMovieSearchList() : PagingSource<Int, SearchEntity> {
        return movieDataBase.getMovieSearchDao().getMovieSearch()
    }

    override fun getMovieDetailEntity(imdbID: String) : MovieDetailEntity? {
        return movieDataBase.getMovieDetail().getMovieDetail(imdbID = imdbID)
    }

    override suspend fun addMovieDetailEntity(movieDetailEntity: MovieDetailEntity) {
        movieDataBase.getMovieDetail().addMovieDetail(movieDetailEntity = movieDetailEntity)
    }

}