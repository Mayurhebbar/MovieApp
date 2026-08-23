package com.example.paginglibrary2.data.remote

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.example.paginglibrary2.data.local.entity.RemoteKeysEntity
import com.example.paginglibrary2.data.local.entity.SearchEntity
import com.example.paginglibrary2.data.local.repository.MovieLocalRepository
import com.example.paginglibrary2.data.remote.repository.MovieRemoteRepository

@OptIn(ExperimentalPagingApi::class)
class MovieRemoteMediator(
    val movieRemoteRepository: MovieRemoteRepository,
    val movieLocalRepository: MovieLocalRepository,
    val query: String
) : RemoteMediator<Int, SearchEntity>() {
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, SearchEntity>
    ): MediatorResult {
        if(query.isBlank()){
            return MediatorResult.Success(endOfPaginationReached = true)
        }
        return try {
            val currentPage = when (loadType) {
                LoadType.REFRESH -> {
                    val remoteKeysEntity = getRemoteClosestKeys(state)
                    remoteKeysEntity?.nextKey?.minus(1) ?: 1
                }

                LoadType.APPEND -> {
                    val remoteKeysEntity = getRemoteLastKeys(state)
                    val nextPage = remoteKeysEntity?.nextKey ?: return MediatorResult.Success(
                        endOfPaginationReached = remoteKeysEntity != null
                    )
                    nextPage
                }

                LoadType.PREPEND -> {
                    val remoteKeysEntity = getRemoteFirstKeys(state)
                    val prevPage = remoteKeysEntity?.prevKey ?: return MediatorResult.Success(
                        endOfPaginationReached = remoteKeysEntity != null
                    )
                    prevPage
                }
            }

            val searchResponse =
                movieRemoteRepository.getMovieSearchList(query = query, currentPage.toString())
            val isSearchResponseSuccess = searchResponse.Response == "True"
            val endOfPaginationReached =
                !isSearchResponseSuccess || searchResponse.Search.isNullOrEmpty()
            val prevKey = if(currentPage==1) null else currentPage-1
            val nextKey = if(endOfPaginationReached) null else currentPage+1

            movieLocalRepository.loadSearchResults(searchResponse,loadType,prevKey,nextKey)

            MediatorResult.Success(endOfPaginationReached = endOfPaginationReached)
        } catch (exception : Exception){
            Log.e("PagingDebug", "Error in Mediator: ${exception.message}")
            MediatorResult.Error(exception)
        }

    }


    private suspend fun getRemoteClosestKeys(state: PagingState<Int, SearchEntity>) : RemoteKeysEntity?{
        return state.anchorPosition?.let { position -> state.closestItemToPosition(position) }?.let { searchEntity ->
            movieLocalRepository.getRemoteKeys(searchEntity.imdbID)
        }
    }

    private suspend fun getRemoteLastKeys(state: PagingState<Int, SearchEntity>) : RemoteKeysEntity? {
        return state.pages.lastOrNull { it.data.isNotEmpty() }?.lastOrNull()?.let { searchEntity ->
            movieLocalRepository.getRemoteKeys(searchEntity.imdbID)
        }
    }


    private suspend fun getRemoteFirstKeys(state: PagingState<Int, SearchEntity>) : RemoteKeysEntity?{
        return state.pages.firstOrNull { it.data.isNotEmpty() }?.firstOrNull()?.let { searchEntity ->
            movieLocalRepository.getRemoteKeys(searchEntity.imdbID)
        }
    }
}