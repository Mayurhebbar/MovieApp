package com.example.paginglibrary2.di

import android.content.Context
import androidx.room.Room
import com.example.paginglibrary2.data.local.db.MovieDataBase
import com.example.paginglibrary2.data.local.repository.MovieLocalDataSource
import com.example.paginglibrary2.data.local.repository.MovieLocalRepository
import com.example.paginglibrary2.data.network.MovieNetworkService
import com.example.paginglibrary2.data.remote.MovieRemoteDataSource
import com.example.paginglibrary2.data.remote.repository.MovieRemoteRepository
import com.example.paginglibrary2.domain.MovieDataRepository
import com.example.paginglibrary2.domain.repository.MovieRepository
import com.example.paginglibrary2.utils.Constants.BASE_URL
import com.example.paginglibrary2.utils.Constants.MOVIE_DB_NAME
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    @Provides
    @Singleton
    fun getRetrofit(): Retrofit {
        return Retrofit.Builder().baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()).build()
    }

    @Provides
    @Singleton
    fun getMovieNetworkService(retrofit: Retrofit): MovieNetworkService {
        return retrofit.create(MovieNetworkService::class.java)
    }

    @Provides
    @Singleton
    fun getMovieDataBase(@ApplicationContext context: Context): MovieDataBase {
        return Room.databaseBuilder(
            context = context,
            MovieDataBase::class.java,
            MOVIE_DB_NAME
        ).build()
    }

    @Provides
    @Singleton
    fun getMovieRemoteRepository(movieNetworkService: MovieNetworkService): MovieRemoteRepository {
        return MovieRemoteDataSource(movieNetworkService)
    }

    @Provides
    @Singleton
    fun getMovieLocalRepository(movieDataBase: MovieDataBase): MovieLocalRepository {
        return MovieLocalDataSource(movieDataBase)
    }

    @Provides
    @Singleton
    fun getMovieRepository(
        movieRemoteRepository: MovieRemoteRepository,
        movieLocalRepository: MovieLocalRepository
    ): MovieRepository {
        return MovieDataRepository(movieRemoteRepository, movieLocalRepository)
    }

}